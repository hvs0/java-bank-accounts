# Java Bank Accounts

A small Swing desktop program that models a bank account: deposits, withdrawals,
balance checks and a transaction history.

- Money is stored as `BigDecimal`, so amounts are exact.
- Withdrawals that would overdraw the account are rejected.
- Standard library only.

## Requirements

- JDK 17 or newer

## Build and run

```sh
mkdir -p out
javac -d out src/*.java
java -cp out Main
```

## Files

- `src/BankAccount.java`: the account model and its rules.
- `src/Main.java`: the Swing window.

## License

No license is granted. All rights are reserved by the author.
