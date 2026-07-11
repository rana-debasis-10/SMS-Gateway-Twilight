# Twilight SMS Gateway

> **A lightweight standalone Java HTTP server that transforms an Android device into a secure SMS Gateway for OTP delivery and backend communication.**

Twilight SMS Gateway is a standalone Java application designed to expose secure REST APIs for sending SMS messages directly through an Android device's SIM card.

Unlike traditional Spring Boot applications, this gateway is built using Java's built-in **`com.sun.net.httpserver.HttpServer`**, making it lightweight, fast to start, and free from external server dependencies.

The gateway is primarily designed to integrate with backend services such as the Twilight Food Delivery Platform for OTP verification and authentication workflows.

---

# Features

## Lightweight Architecture

- Standalone Java HTTP Server
- Built using `com.sun.net.httpserver.HttpServer`
- No Spring Boot dependency
- No Servlet Container
- Fast startup
- Minimal memory footprint
- Embedded HTTP Server

---

## SMS Delivery

- Send SMS directly using the Android device's SIM through **Termux:API**
- REST API Interface
- OTP Delivery
- Backend Integration

---

## Security

- BCrypt encrypted API Key authentication
- Secure request validation
- Unauthorized request protection
- Configurable secret management
- Stateless REST API

---

## REST APIs

### Health Check

```http
GET /
```

Response

```text
Server is Up!
```

---

### Send SMS

```http
POST /send-sms HTTP/1.1
Host: YOUR_DEVICE_IP
Content-Type: application/json
X-API-KEY: YOUR_SECRET_KEY
```

Request Body

```json
{
    "number": "9876543210",
    "otp": "384512"
}
```

Response

```http
HTTP/1.1 200 OK
```

---

# Authentication

All protected endpoints require an API Key.

The configured secret is securely stored using **BCrypt Password Encoding**, ensuring that plaintext API keys are never stored.

Example

```http
X-API-KEY: YOUR_SECRET_KEY
```

---

# Architecture

```
                  Spring Boot Backend
                          │
                   HTTP REST Request
                          │
               Twilight SMS Gateway
          (Java HttpServer + Authentication)
                          │
                  BCrypt API Key Validation
                          │
                     Termux:API Plugin
                          │
                  Android SMS Manager
                          │
                     Mobile Network
                          │
                        Recipient
```

---

# Technology Stack

| Category | Technology |
|-----------|------------|
| Language | Java |
| HTTP Server | `com.sun.net.httpserver.HttpServer` |
| Platform | Android |
| SMS Interface | Termux:API |
| Security | BCrypt Password Encoder |
| Authentication | API Key |
| Communication | REST |
| Build Tool | Gradle |
| IDE | Android Studio |

---

# Use Cases

- OTP Authentication
- User Registration
- Login Verification
- Password Reset
- Internal Notifications
- Backend Service Integration
- Development & Testing

---

# Integration Example

Example Spring Boot configuration

```yaml
message:
  endpoint: http://YOUR_DEVICE_IP
  key: YOUR_SECRET_KEY
```

The backend can securely invoke the SMS Gateway to send OTPs and verification messages without relying on external SMS providers.

---

# Why This Project?

While developing Twilight, I wanted complete control over OTP delivery without depending on third-party SMS providers.

Instead of integrating commercial SMS APIs, I designed and implemented a lightweight self-hosted HTTP service capable of securely receiving authenticated HTTP requests and sending SMS messages directly through an Android device using **Termux:API**.

This project helped me gain practical experience with:

- Java Networking
- HTTP Server Development
- REST API Design
- Secure API Authentication
- BCrypt Password Encoding
- Android SMS Integration
- Infrastructure Engineering
- Backend Service Communication

---

# Future Improvements

- HTTPS Support
- SMS Delivery Reports
- Rate Limiting
- Message Queue
- Multi-device Support
- Request Logging
- Metrics & Monitoring
- Web Dashboard
- Scheduled Messaging
- SMS Templates

---

# Related Projects

## Twilight Backend

Production-oriented multi-outlet food delivery platform built with Spring Boot.

## Twilight Flutter

Flutter application for Customers and Delivery Partners.

---

# Author

**Debasis Rana**

B.Tech Information Technology

University of Calcutta

Backend Engineering • Distributed Systems • Java Infrastructure

GitHub

https://github.com/rana-debasis-10

---

# Project Status

Twilight SMS Gateway is actively maintained as part of the Twilight ecosystem.

The project demonstrates how lightweight Java infrastructure can be used to securely bridge backend systems with Android devices, enabling self-hosted SMS delivery without relying on external SMS providers while exploring secure API design and infrastructure engineering.