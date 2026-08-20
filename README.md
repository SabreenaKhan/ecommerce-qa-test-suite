# E-Commerce Web & REST API Test Suite

A comprehensive Quality Assurance testing suite covering manual test case design, defect tracking, REST API verification, and UI automation.

## Target Applications Under Test (AUT)
- **Web UI:** [SauceDemo (Swag Labs)](https://www.saucedemo.com/)
- **REST API:** [ReqRes Mock API](https://reqres.in/)

## Project Structure
- `/manual-test-cases/`: Detailed Excel/CSV sheets containing Test Scenarios, BVA/EP test cases, and Traceability Matrix (RTM).
- `/bug-reports/`: Detailed defect reports with steps to reproduce, actual vs. expected results, severity, and priority levels.
- `/api-testing/`: Postman Collections with JSON assertions for status codes, headers, and payload validation.
- `/automation-tests/`: Basic automation scripts for end-to-end user journeys using Selenium WebDriver.

## Key Coverage Areas
- **Functional Testing:** Login authentication, Product search & filters, Add to Cart, Checkout flow.
- **Non-Functional & Boundary Testing:** Input field boundary checks, session timeouts, and negative payment scenarios.
- **API Testing:** CRUD operations, 200/201/400/404 HTTP status code validations, and schema structure checks.
