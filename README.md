# 🌦️ Weather App Backend

A Spring Boot REST API that fetches real-time weather information and multi-day weather forecasts using the WeatherAPI service.

## 🚀 Features

- Get current weather information by city name
- Get weather forecast for multiple days
- Clean layered architecture (Controller → Service → DTO)
- External API integration with WeatherAPI
- JSON response handling using DTOs
- RESTful API design

## 🏗️ Project Structure

```text
src/main/java/org/cfs/weatherapp
│
├── controller
│   └── controller.java
│
├── service
│   └── WeatherService.java
│
├── dto
│   ├── Root.java
│   ├── Current.java
│   ├── Location.java
│   ├── Forecast.java
│   ├── Forecastday.java
│   ├── Day.java
│   ├── Hour.java
│   ├── Condition.java
│   ├── Astro.java
│   ├── DayTemp.java
│   ├── WeatherResponse.java
│   └── WeatherForcastResponse.java
│
└── WeatherAppApplication.java
```

## 🛠️ Technologies Used

- Java 25
- Spring Boot
- Maven
- REST API
- RestTemplate
- WeatherAPI

## ⚙️ Configuration

Add your WeatherAPI credentials in:

```properties
application.properties
```

```properties
weather.api.key=YOUR_API_KEY
weather.api.url=https://api.weatherapi.com/v1/current.json
weather.api.forecast.url=https://api.weatherapi.com/v1/forecast.json
```

## 📌 API Endpoints

### Current Weather

```http
GET /weather/current?city=Delhi
```

### Weather Forecast

```http
GET /weather/forecast?city=Delhi&days=3
```

## 📥 Sample Response

```json
{
  "city": "Delhi",
  "region": "Delhi",
  "country": "India",
  "temperature": 35.2,
  "condition": "Sunny"
}
```

## ▶️ Running the Application

Clone the repository:

```bash
git clone https://github.com/your-username/weather-app-backend.git
```

Navigate to the project:

```bash
cd weather-app-backend
```

Run the application:

```bash
mvn spring-boot:run
```

Server starts on:

```text
http://localhost:8080
```

## 🎯 Learning Outcomes

- Spring Boot REST APIs
- External API Integration
- DTO Mapping
- JSON Parsing
- Layered Architecture
- Error Debugging & Exception Handling

## 👨‍💻 Author

Motilal Gupta
