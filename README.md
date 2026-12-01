# SauceDemo Selenium Test Automation (Java)

Automated UI tests for the practice site [SauceDemo](https://www.saucedemo.com/) using **Selenium WebDriver (Java)**, **TestNG** and **Maven**.

## What is covered (8 test cases)

| ID | Scenario | Type |
|----|----------|------|
| TC01 | Valid login opens the Products page | Positive |
| TC02 | Login with a wrong password shows an error | Negative |
| TC03 | Locked-out user cannot log in | Negative |
| TC04 | Login with an empty username shows an error | Negative |
| TC05 | Adding an item updates the cart badge | Positive |
| TC06 | Removing an item clears the cart badge | Positive |
| TC07 | End-to-end checkout shows the order confirmation | Positive |
| TC08 | Checkout without a first name shows an error | Negative |

## Tools

Java 11+, Selenium WebDriver 4, TestNG, Maven, Google Chrome

## How to run

1. Install JDK 11 or higher, Maven and Google Chrome.
2. In the project folder, run: `mvn test`

Selenium 4 downloads the matching Chrome driver automatically. To run without opening a browser window, uncomment the headless line in `BaseTest.java`.
You can also import the project into Eclipse or IntelliJ as a Maven project and run `testng.xml`.

## Notes

- Explicit waits (`WebDriverWait`) are used instead of fixed sleeps.
- `BaseTest` opens a fresh browser before each test and closes it after.
- Add your own manual test case sheet (Excel) to this repository for reference.
