package com.nasa.apod.controller;

import com.nasa.apod.model.NasaApodResponse;
import com.nasa.apod.service.NasaApodService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/apod")
@CrossOrigin(origins = "${cors.allowed-origins:http://localhost:3000}")
public class ApodController {

    private final NasaApodService nasaApodService;

    public ApodController(NasaApodService nasaApodService) {
        this.nasaApodService = nasaApodService;
    }

    @GetMapping("/today")
    public ResponseEntity<?> getTodayApod() {
        try {
            NasaApodResponse apod = nasaApodService.getTodayApod();
            return ResponseEntity.ok(apod);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to fetch today's APOD", "message", e.getMessage()));
        }
    }

    @GetMapping("/date/{date}")
    public ResponseEntity<?> getApodByDate(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        try {
            NasaApodResponse apod = nasaApodService.getApodByDate(date.toString());
            return ResponseEntity.ok(apod);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to fetch APOD for date: " + date, "message", e.getMessage()));
        }
    }

    @GetMapping("/range")
    public ResponseEntity<?> getApodByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        try {
            List<NasaApodResponse> apods = nasaApodService.getApodByDateRange(
                    startDate.toString(), endDate.toString());
            return ResponseEntity.ok(apods);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to fetch APOD range", "message", e.getMessage()));
        }
    }

    @GetMapping("/recent")
    public ResponseEntity<?> getRecentApods() {
        try {
            LocalDate endDate = LocalDate.now();
            LocalDate startDate = endDate.minusDays(6); // Last 7 days
            List<NasaApodResponse> apods = nasaApodService.getApodByDateRange(
                    startDate.toString(), endDate.toString());
            return ResponseEntity.ok(apods);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to fetch recent APODs", "message", e.getMessage()));
        }
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of("status", "UP", "service", "NASA APOD API"));
    }
}