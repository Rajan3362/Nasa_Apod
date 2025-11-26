# 🚀 NASA APOD Explorer

A full-stack web application that explores NASA's Astronomy Picture of the Day (APOD) API. Built with Java Spring Boot backend and React frontend.

![NASA APOD Explorer](https://img.shields.io/badge/NASA-APOD%20Explorer-blue)
![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-green)
![React](https://img.shields.io/badge/React-18-blue)

## ✨ Features

### Backend (Java Spring Boot)
- ✅ RESTful API with proper endpoints
- ✅ Caching with Caffeine (1-hour expiry, 100 max entries)
- ✅ Error handling and fallback mechanisms
- ✅ NASA API integration with rate limit handling
- ✅ CORS configuration for frontend communication

### Frontend (React)
- ✅ **Dual View Modes**: Detail view and Gallery view
- ✅ **Search Functionality**: Search through APOD titles and explanations
- ✅ **Favorites System**: Save/remove favorites with localStorage persistence
- ✅ **Random APOD**: Discover random historical astronomy pictures
- ✅ **Date Picker**: Browse APODs by specific dates
- ✅ **HD Image Support**: Direct links to high-definition versions
- ✅ **Responsive Design**: Works on desktop, tablet, and mobile
- ✅ **Real-time Connection Monitoring**: Backend status indicator

## 🏗 Architecture
Nasa_Apod/
├── nasa-apod-backend/ # Java Spring Boot
│ ├── src/main/java/com/nasa/apod/
│ │ ├── controller/ # REST Controllers
│ │ ├── service/ # Business Logic
│ │ ├── model/ # Data Models
│ │ └── config/ # Configuration
│ └── application.properties
└── nasa-apod-frontend/ # React Application
├── src/
│ ├── App.js # Main Component
│ ├── styles/App.css # Styling
│ └── assets/ # Static Assets
└── package.json

## 🚀 Quick Start

### Prerequisites
- Java 17 or higher
- Node.js 16 or higher
- Maven 3.6+

### Installation & Running

1. **Clone the repository**
```bash
git clone https://github.com/Rajan3362/Nasa_Apod.git
cd Nasa_Apod
