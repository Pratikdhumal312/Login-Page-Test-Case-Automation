# Janitri Dashboard — Login UI Automation (Selenium + TestNG + POM)

This project automates core login-page scenarios for **https://dev-dash.janitri.in/**

## Tech
- Java 17
- Selenium 4
- TestNG
- WebDriverManager
- Maven
- Page Object Model (POM)

## Scenarios covered
- Login button disabled when fields are empty
- Password masked by default & eye-toggle to unmask/mask
- Invalid login shows error message
- Presence of critical elements (title, user id, password, login button, eye icon)

## Run locally
```bash
mvn -version
mvn clean test
```

> The framework auto-installs the right ChromeDriver using WebDriverManager.

## Notes
- Framework sets Chrome preferences to **allow notifications**.
- Page object uses resilient locator strategy (tries common ids/names/placeholders).
