# Day4 Project 1 Phase 2

## Project Name
day4proj1phase2

## Objective
This project demonstrates:

- Exception Handling
- Custom Exception
- Dynamic User Input using Scanner
- File Logging using FileWriter
- Looping for Multiple Users
- Maven Project Structure

---

## Features

### 1. Dynamic User Input
The application accepts:
- Username
- Age

from the user through the console.

---

### 2. Custom Exception Handling
If the user's age is below 18,
a custom exception called:

`InvalidAgeException`

will be thrown.

---

### 3. Error Logging
All exceptions are logged into:

`error.log`

with:
- Error message
- Timestamp

using:
- FileWriter
- BufferedWriter
- LocalDateTime

---

### 4. Multiple User Support
The application runs continuously in a loop until the user enters:

```text
exit