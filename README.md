# Java Bank Accounts

A Swing desktop program that models a bank account. Deposit and withdraw money, see the balance, and review the transaction history. Amounts use `BigDecimal`, so money is never rounded by floating-point errors, and overdrafts are refused.

## Project structure

```
java-bank-accounts/
├── pom.xml
├── README.md
└── src/main/java/com/hvs0/bankaccounts/
    ├── BankAccount.java   # account rules: deposit, withdraw, history
    └── Main.java          # Swing window
```

## Requirements

- JDK 17 or newer (JDK 21 was used for testing)
- Maven 3.6 or newer (optional; the build also works with plain `javac`)

## Build

With Maven (produces `target/java-bank-accounts-1.0.0.jar`):

```sh
mvn clean package
```

Without Maven, compile the sources into an `out` folder:

```sh
mkdir -p out
javac -d out src/main/java/com/hvs0/bankaccounts/*.java
```

## Run

With the jar built by Maven:

```sh
java -jar target/java-bank-accounts-1.0.0.jar
```

Or from the compiled `out` folder:

```sh
java -cp out com.hvs0.bankaccounts.Main
```

Type an amount, then press **Deposit** or **Withdraw**. The balance and history update after each change. A withdrawal larger than the balance shows an error and changes nothing.

## Notes

- The main class is `com.hvs0.bankaccounts.Main`. It is set in `pom.xml` so the jar starts on its own.
- Standard library only. There are no external dependencies.

## License

No license is granted. All rights are reserved by the author.
