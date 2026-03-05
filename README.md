# WireMock Sample Project

A simple Java project demonstrating the usage of **WireMock** for mocking REST APIs in unit tests.

## Overview

This project provides a basic example of:
- Setting up a Gradle project with WireMock.
- Creating an `ApiClient` using Apache HttpClient.
- Writing a JUnit 5 test that uses a WireMock server to stub API responses and verify client behavior.

## Prerequisites

- **Java JDK 21** or higher.
- **Gradle** (The project includes a Gradle Wrapper, so you don't need a standalone installation).

## Project Structure

```text
.
├── build.gradle                # Gradle build configuration
├── gradlew                     # Gradle wrapper script (Unix)
├── gradlew.bat                 # Gradle wrapper script (Windows)
├── gradle/                     # Gradle wrapper components
└── src/
    ├── main/java/wiremock/sample/
    │   └── ApiClient.java      # Sample API client implementation
    └── test/java/wiremock/sample/
        └── ApiClientTest.java  # WireMock-based unit tests
```

## Getting Started

### 1. Clone the project
```bash
git clone <repository-url>
cd wiremock-sample
```

### 2. Run the tests
You can run the tests using the Gradle Wrapper:

**On Unix (macOS/Linux):**
```bash
./gradlew test
```

**On Windows:**
```bash
gradlew.bat test
```

## How It Works

### ApiClient
The `ApiClient` supports the following operations:
- **GET**: Makes a request to `${baseUrl}/api/sample`.
- **POST**: Makes a request with a JSON body to `${baseUrl}/api/sample`.
- **PUT**: Makes a request with a JSON body to `${baseUrl}/api/sample`.
- **PATCH**: Makes a request with a JSON body to `${baseUrl}/api/sample`.

### ApiClientTest
The test class performs the following steps for each method (GET, POST, PUT, PATCH):
1. **Setup**: Starts a WireMock server on port `8089` before each test.
2. **Stubbing**: Configures WireMock to return a predefined JSON response when the corresponding HTTP request is made to `/api/sample`. For write operations (POST, PUT, PATCH), it also verifies the request body.
3. **Execution**: Calls the `ApiClient`'s method.
4. **Verification**: Asserts that the response matches the stubbed data and verifies that the request was actually received by the mock server with the expected details.
5. **Teardown**: Stops the WireMock server after each test.

## Technologies Used

- **Java 21**
- **Gradle 8.5**
- **WireMock (JRE8 version)**
- **Apache HttpClient**
- **JUnit 5**