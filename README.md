# Cash Flow Minimizer

## Problem Statement

A group of friends records expenses and debts during a trip in the form:

```text
PersonA PersonB Amount
```

Meaning:

```text
PersonA owes PersonB Amount
```

After many transactions, the debt network becomes complex because a person may both owe money to some people and receive money from others.

The objective is to simplify all debts and generate the minimum set of transactions required to settle everyone's balance.

---

## Goals

The optimized settlement must satisfy:

- Every person's final balance becomes zero.
- The total amount paid and received remains unchanged.
- Unnecessary intermediate transactions are removed.
- The number of money transfers is minimized.

---

## Approach

Instead of processing every debt separately, we calculate the **net balance** of each person.

### Net Balance

For every transaction:

```text
Debtor  -> loses money
Creditor -> gains money
```

We maintain:

```java
balance[debtor]  -= amount;
balance[creditor] += amount;
```

After processing all transactions:

| Balance | Meaning |
|----------|----------|
| Negative | Person must pay money |
| Positive | Person should receive money |
| Zero | Already settled |

---

## Example

### Input Transactions

```text
Tom Jerry 1000
Jerry Spike 1000
Spike Tom 500
```

### Net Balances

```text
Tom    = -500
Jerry  = 0
Spike  = +500
```

### Optimized Settlement

Instead of:

```text
Tom -> Jerry -> Spike
```

We directly settle:

```text
Tom -> Spike : 500
```

Only one transaction is needed.

---

## Algorithm

### Step 1: Compute Net Balances

Traverse all transactions and calculate each person's final balance.

Example:

```text
Alice -> Bob : 4000
Bob -> Charlie : 2000
Charlie -> David : 1000
David -> Alice : 500
```

Balances:

```text
Alice   = -3500
Bob     = +2000
Charlie = +1000
David   = +500
```

---

### Step 2: Separate Debtors and Creditors

Create two queues:

#### Debtors

People having negative balance.

```text
Alice : 3500
```

#### Creditors

People having positive balance.

```text
Bob     : 2000
Charlie : 1000
David   : 500
```

---

### Step 3: Greedy Settlement

Pick:

- One debtor
- One creditor

Transfer:

```text
min(debt, credit)
```

Example:

```text
Alice owes 3500
Bob should receive 2000

Alice -> Bob : 2000
```

Updated balances:

```text
Alice owes 1500
Bob settled
```

Continue until all balances become zero.

---

## Algorithm Flow

```text
Read Input
    |
    v
Store Transactions
    |
    v
Compute Net Balances
    |
    v
Create Debtor Queue
Create Creditor Queue
    |
    v
While both queues are not empty
    |
    v
Match Debtor and Creditor
    |
    v
Transfer min(debt, credit)
    |
    v
Update Remaining Balances
    |
    v
Repeat
    |
    v
Output Optimized Transactions
```

---

## Input Format

```text
N
Debtor Creditor Amount
Debtor Creditor Amount
...
```

Where:

- `N` = Number of transactions
- `Debtor` = Person who owes money
- `Creditor` = Person who should receive money
- `Amount` = Money owed

---

## Sample Input

```text
4
Alice Bob 4000
Bob Charlie 2000
Charlie David 1000
David Alice 500
```

---

## Sample Output

```text
Alice pays Bob 2000
Alice pays Charlie 1000
Alice pays David 500
```

---

## Dry Run

### Initial Transactions

```text
Alice -> Bob      4000
Bob -> Charlie    2000
Charlie -> David  1000
David -> Alice     500
```

### Net Balance Calculation

```text
Alice   = -4000 + 500  = -3500
Bob     = +4000 -2000 = +2000
Charlie = +2000 -1000 = +1000
David   = +1000 -500  = +500
```

### Settlement

```text
Alice -> Bob      2000
Alice -> Charlie  1000
Alice -> David     500
```

### Final Balances

```text
Alice   = 0
Bob     = 0
Charlie = 0
David   = 0
```

All balances are settled.

---

## Correctness

The algorithm works because:

1. Every transaction only affects the net balance of two people.
2. Net balance completely represents a person's financial position.
3. Settling debtors directly with creditors preserves the total flow of money.
4. Every settlement reduces at least one unsettled balance to zero.
5. The process continues until all balances become zero.

Therefore, the generated transactions are always valid.

---

## Complexity Analysis

Let:

- `N` = Number of transactions
- `P` = Number of unique people

### Time Complexity

Balance computation:

```text
O(N)
```

Queue construction:

```text
O(P)
```

Settlement:

```text
O(P)
```

Total:

```text
O(N + P)
```

---

### Space Complexity

Balance Map:

```text
O(P)
```

Debtor Queue:

```text
O(P)
```

Creditor Queue:

```text
O(P)
```

Total:

```text
O(P)
```

---

## Features

- Supports any number of transactions.
- Supports any number of people.
- Handles large amounts using `long`.
- Eliminates unnecessary intermediate payments.
- Produces a simplified settlement plan.
- Efficient with linear time complexity.

---

## Technologies Used

- Java
- HashMap
- Queue (LinkedList)
- Greedy Algorithm
