# Code Testing Results
**Project:** BankingSystem  
**Reviewed File:** BankingSystem.java  
**Test Type:** JUnit Test Assertions

## Overview

A test was conducted on the `BankingSystem.java` file to confirm that all existing account features behave as expected, and that input normalization, validation checks, and edge-case protections were implemented successfully.

## Test Cases

| No. | Description | Test Case Values | Expected | Actual | Status |
|---|---|---|---|---|---|
| 1 | **Valid Account Initialization (with whitespace)** | `"  Alice  "`, `500.0` | `Account Name: Alice`, `Balance: 500.00` | `Account Name: Alice`, `Balance: 500.00` | Passed |
| 2 | **Blank Account Name & Negative Initial Balance** | `"   "`, `-250.0` | `Account Name: Unnamed Account`, `Balance: 0.00` | `Account Name: Unnamed Account`, `Balance: 0.00` | Passed |
| 3 | **Null Account Name & NaN Initial Balance** | `null`, `Double.NaN` | `Account Name: Unnamed Account`, `Balance: 0.00` | `Account Name: Unnamed Account`, `Balance: 0.00` | Passed |
| 4 | **Valid Deposit** | Initial: `1000.0`, Deposit: `250.50` | `"Deposit Successful!"`, `"New balance: 1250.50"` | `"Deposit Successful!"`, `"New balance: 1250.50"` | Passed |
| 5 | **Invalid Deposit** *(zero amount)* | Initial: `1000.0`, Deposit: `0.0` | `"Invalid amount: Deposit must be a finite number greater than zero."` | `"Invalid amount: Deposit must be a finite number greater than zero."` | Passed |
| 6 | **Invalid Deposit** *(negative amount)* | Initial: `1000.0`, Deposit: `-50.0` | `"Invalid amount: Deposit must be a finite number greater than zero."` | `"Invalid amount: Deposit must be a finite number greater than zero."` | Passed |
| 7 | **Invalid Deposit** *(non-finite / Infinity)* | Initial: `1000.0`, Deposit: `Double.POSITIVE_INFINITY` | `"Invalid amount: Deposit must be a finite number greater than zero."` | `"Invalid amount: Deposit must be a finite number greater than zero."` | Passed |
| 8 | **Valid Withdrawal** | Initial: `1000.0`, Withdraw: `400.0` | `"Withdrawal Successful!"`, `"New balance: 600.00"` | `"Withdrawal Successful!"`, `"New balance: 600.00"` | Passed |
| 9 | **Withdrawal Exceeding Balance** *(insufficient funds)* | Balance: `600.0`, Withdraw: `700.0` | `"Insufficient Balance."` | `"Insufficient Balance."` | Passed |
| 10 | **Exact Balance Withdrawal** | Balance: `600.0`, Withdraw: `600.0` | `"Withdrawal Successful!"`, `"New balance: 0.00"` | `"Withdrawal Successful!"`, `"New balance: 0.00"` | Passed |
| 11 | **Invalid Withdrawal** *(negative amount)* | Balance: `0.0`, Withdraw: `-20.0` | `"Invalid amount: Withdrawal must be a finite number greater than zero."` | `"Invalid amount: Withdrawal must be a finite number greater than zero."` | Passed |
| 12 | **Invalid Withdrawal** *(non-finite / NaN)* | Balance: `0.0`, Withdraw: `Double.NaN` | `"Invalid amount: Withdrawal must be a finite number greater than zero."` | `"Invalid amount: Withdrawal must be a finite number greater than zero."` | Passed |

## Update Notes & Verification Summary

- **Account Initialization & Normalization:** Verified that null or blank account names safely default to `"Unnamed Account"`, extra whitespace is trimmed, and negative or non-finite (`NaN`) initial balances default to `0.00`.
- **Transaction Input Validation:** Verified that zero, negative, infinite, and `NaN` amounts are rejected on both `deposit()` and `withdraw()` without altering the account balance.
- **Overdraft & Boundary Handling:** Verified that withdrawals exceeding the current balance are blocked with `"Insufficient Balance."`, while withdrawing the exact remaining balance succeeds and updates the balance to `0.00`.