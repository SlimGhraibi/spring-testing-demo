Spring Testing Demo
====================

This project shows:
- Unit tests with Mockito (@Mock, @InjectMocks)
- Integration tests with @SpringBootTest and profile 'it' (application-it.properties)
- End-to-End tests using TestRestTemplate
- Selenium UI test using WebDriverManager + Selenium

How to run:
1) Unit tests:
   mvn -DskipITs=false -DskipSelenium=false -DskipTests=false test

2) Integration and UI tests (failsafe):
   mvn -DskipTests=true -DskipITs=false -DskipSelenium=false verify

Notes:
- The Selenium test expects the application to be running on http://localhost:8080
  (you can start it with `mvn spring-boot:run` in another terminal).
- WebDriverManager downloads the required driver for your browser automatically.
