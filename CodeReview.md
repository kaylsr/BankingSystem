# CODE REVIEW – BankingSystem

**Project:** BankingSystem  
**Role:** Code Reviewer  
**Purpose:** Identify issues and possible improvements in the original Java program.

## Code Review Findings

| No. | Finding | Category | Description |
|---|---|---|---|
| 1 | Poor Variable Naming | Naming Conventions | The variable `a` used in the `deposit()` and `withdraw()` methods does not clearly describe its purpose. Using descriptive names, such as `amount`, would make the code easier to understand and maintain. |
| 2 | Lack of Encapsulation | Encapsulation | The variables `accountName` and `balance` are declared as static without private access modifiers. This allows other classes within the same package to access and modify account information directly. These variables should be private to protect the account data. |
| 3 | No Deposit Amount Validation | Input Validation | The `deposit()` method accepts any amount, including negative and zero values. This can result in incorrect account balances. The method should only accept positive deposit amounts. |
| 4 | No Withdrawal Amount Validation | Logical Errors | The `withdraw()` method only checks whether the amount is less than or equal to the current balance. It does not prevent negative or zero withdrawals. A negative withdrawal can even increase the account balance. Proper validation should be added before processing the transaction. |
| 5 | No Input Exception Handling | Exception Handling | The program uses `Scanner` methods such as `nextInt()` and `nextDouble()` without exception handling. Entering letters or other invalid inputs can cause an `InputMismatchException` and terminate the program unexpectedly. |
| 6 | No Initial Balance Validation | Software Reliability | The account balance is initialized directly to 1000 without any validation mechanism. If the program is modified to accept an initial balance, it should ensure that the value is valid and non-negative to prevent an invalid account state. |
| 7 | Use of Static Variables | Maintainability and Reusability | The account information is stored using static variables, meaning the data belongs to the class rather than an individual account object. This makes it difficult to create and manage multiple bank accounts independently. Using instance variables would make the program more reusable. |
| 8 | Poor Transaction Amount Formatting | Code Formatting | The program displays the account balance using regular `println()` statements without specifying decimal formatting. Since the program handles money, using `printf()` with two decimal places would make the displayed amounts more consistent and readable. |
| 9 | Hardcoded Account Information | Maintainability | The account name and initial balance are directly assigned in the program. This limits flexibility when creating accounts with different information. Using a constructor or allowing account details to be provided would make the program easier to reuse. |
| 10 | Repetitive Menu Conditions | Code Organization | The program uses multiple `if-else` statements to handle menu selections. A `switch` statement would make the menu logic more organized and easier to read, especially when adding more banking options. |
| 11 | Scanner Resource Not Closed | Software Reliability | The `Scanner` object is not closed after the program finishes. Closing the scanner when it is no longer needed helps manage resources properly. |
| 12 | Missing Test Cases | Testing | The program does not include test cases to verify whether deposits, withdrawals, and account balance updates work correctly. It should be tested using valid and invalid amounts, insufficient balances, and unexpected user inputs to ensure that the program behaves as expected. |

## Conclusion

The original BankingSystem program performs basic banking operations, but it has several issues involving input validation, exception handling, encapsulation, and code organization. Addressing these findings will help make the program more reliable, maintainable, and easier to reuse.
