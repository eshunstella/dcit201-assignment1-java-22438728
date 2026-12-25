# DCIT 201 Assignment 1 (Java)
# DCIT 201 Assignment 1 (Java)

**Name:** Stella Eshun
**Student ID:** 22438728
**Repository:** https://github.com/eshunstella/dcit201-assignment1-java-22438728

## Q1: Encapsulation

### How to run
    cd q1-encapsulation
    javac *.java
    java WalletTest

### Output
```
Deposit 8000: true
Deposit -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to self: false
Transfer to null: false
Withdraw more than balance: false
Break daily limit: false
Change PIN, wrong old PIN: false
Change PIN, bad new PIN: false
Change PIN: true
Withdraw with old PIN: false
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama Mensah (024****567): GHS 7200.00
Transactions: 3
Kofi Boateng (055****567): GHS 300.00
Transactions: 1
```
Question 1
There is no setBalance() because the balance should only change through deposits, withdrawals and transfers, which check the rules. There is no getPin() because no outside code needs to read the PIN; the class checks it itself. If balance were public, any code could write wallet.balance = 1000000; or make it negative, skipping the PIN, the daily limit and the transaction count.
I used Claude (an AI tool) for a README template, the Q1 test program, and a draft of the Q1 written answer.