package com.nasa.apod.service;

import com.nasa.apod.model.NasaApodResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Arrays;
import java.util.List;

@Service
public class NasaApodService {

    @Value("${nasa.api.url}")
    private String nasaApiUrl;

    @Value("${nasa.api.key}")
    private String nasaApiKey;

    private final RestTemplate restTemplate;

    public NasaApodService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Cacheable(value = "apodCache", key = "#date")
    public NasaApodResponse getApodByDate(String date) {
        String url = UriComponentsBuilder.fromHttpUrl(nasaApiUrl)
                .queryParam("api_key", nasaApiKey)
                .queryParam("date", date)
                .toUriString();

        return restTemplate.getForObject(url, NasaApodResponse.class);
    }

    @Cacheable(value = "apodCache", key = "#startDate + '-' + #endDate")
    public List<NasaApodResponse> getApodByDateRange(String startDate, String endDate) {
        String url = UriComponentsBuilder.fromHttpUrl(nasaApiUrl)
                .queryParam("api_key", nasaApiKey)
                .queryParam("start_date", startDate)
                .queryParam("end_date", endDate)
                .toUriString();

        NasaApodResponse[] responses = restTemplate.getForObject(url, NasaApodResponse[].class);
        return Arrays.asList(responses != null ? responses : new NasaApodResponse[0]);
    }

    @Cacheable(value = "apodCache", key = "'today'")
    public NasaApodResponse getTodayApod() {
        String url = UriComponentsBuilder.fromHttpUrl(nasaApiUrl)
                .queryParam("api_key", nasaApiKey)
                .toUriString();

        return restTemplate.getForObject(url, NasaApodResponse.class);
    }
}