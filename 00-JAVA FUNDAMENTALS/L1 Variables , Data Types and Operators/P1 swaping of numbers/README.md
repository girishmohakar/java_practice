# Java Number Swapping – 3 Different Approaches

> A visual and practical guide to swapping two numbers in Java using three different techniques.

![Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=java)
![Topic](https://img.shields.io/badge/Topic-Variables%20%26%20Operators-blue?style=for-the-badge)
![Level](https://img.shields.io/badge/Level-Beginner-green?style=for-the-badge)

---

## 📌 Problem Statement

Given two integer variables:

```java
int a = 20;
int b = 30;
```

Swap their values without changing the original numbers permanently.

**Expected result:**

| Variable | Before Swapping | After Swapping |
|:---:|:---:|:---:|
| `a` | 20 | 30 |
| `b` | 30 | 20 |

We will explore three approaches:

1. Swapping using a temporary variable.
2. Swapping using addition and subtraction.
3. Swapping using bitwise XOR.

---

## 📚 Table of Contents

- [1. Using a Temporary Variable](#1-using-a-temporary-variable)
- [2. Using Addition and Subtraction](#2-using-addition-and-subtraction)
- [3. Using Bitwise XOR](#3-using-bitwise-xor)
- [4. Comparison of All Three Methods](#4-comparison-of-all-three-methods)
- [5. Practice Challenges](#5-practice-challenges)
- [6. Complete Java Program](#6-complete-java-program)
- [7. Key Takeaways](#7-key-takeaways)

---

# 1. Using a Temporary Variable

### 💡 Concept

This is the simplest and most commonly recommended approach.

We introduce a third variable called `temp` to temporarily store one of the original values.

### Java Code

```java
int a = 20;
int b = 30;

int temp = a;
a = b;
b = temp;

System.out.println("a = " + a);
System.out.println("b = " + b);
```

### 🔍 Step-by-Step Dry Run

| Step | Operation | a | b | temp |
|:---:|---|:---:|:---:|:---:|
| Initial | Original values | 20 | 30 | - |
| 1 | `temp = a` | 20 | 30 | 20 |
| 2 | `a = b` | 30 | 30 | 20 |
| 3 | `b = temp` | 30 | 20 | 20 |

### Visual Explanation

```text
INITIAL VALUES

    a = 20          b = 30


STEP 1: temp = a

    temp = 20       a = 20       b = 30


STEP 2: a = b

    temp = 20       a = 30       b = 30


STEP 3: b = temp

    temp = 20       a = 30       b = 20


FINAL RESULT

    a = 30          b = 20
```

### Why does it work?

The temporary variable protects the original value of `a` before we overwrite it.

Without `temp`, the original value could be lost.

<details>
<summary><strong>🧠 Test Your Understanding</strong></summary>

**Question:** What would happen if we directly wrote:

```java
a = b;
b = a;
```

**Answer:**

Both variables would contain `30`.

Why?

- First, `a` becomes `30`.
- Then, `b` receives the new value of `a`, which is also `30`.

The original value `20` is lost.

</details>

---

# 2. Using Addition and Subtraction

### 💡 Concept

In this approach, we swap two numbers without declaring a third variable.

We use mathematical operations to recover the original values.

### Java Code

```java
int a = 20;
int b = 30;

a = a + b;
b = a - b;
a = a - b;

System.out.println("a = " + a);
System.out.println("b = " + b);
```

### 🔍 Step-by-Step Dry Run

| Step | Calculation | a | b |
|:---:|---|:---:|:---:|
| Initial | Original values | 20 | 30 |
| 1 | `a = 20 + 30` | 50 | 30 |
| 2 | `b = 50 - 30` | 50 | 20 |
| 3 | `a = 50 - 20` | 30 | 20 |

### Visual Explanation

```text
INITIAL

    a = 20
    b = 30


STEP 1: a = a + b

    a = 20 + 30
    a = 50

    a = 50
    b = 30


STEP 2: b = a - b

    b = 50 - 30
    b = 20

    a = 50
    b = 20


STEP 3: a = a - b

    a = 50 - 20
    a = 30

    a = 30
    b = 20


FINAL RESULT

    a = 30
    b = 20
```

### Understanding the Logic

Let's understand what happens mathematically.

**Step 1:**

```text
a = a + b
a = 20 + 30
a = 50
```

We store the sum of both original values in `a`.

**Step 2:**

```text
b = a - b
b = 50 - 30
b = 20
```

We recover the original value of `a` and store it in `b`.

**Step 3:**

```text
a = a - b
a = 50 - 20
a = 30
```

We recover the original value of `b` and store it in `a`.

<details>
<summary><strong>⚠️ Important Limitation: Integer Overflow</strong></summary>

Java's `int` data type has a fixed range:

```text
-2,147,483,648 to 2,147,483,647
```

If the addition exceeds this range, integer overflow occurs.

Consequently, the arithmetic swapping method may produce incorrect results.

For production code, prefer the temporary-variable approach.

</details>

---

# 3. Using Bitwise XOR

### 💡 Concept

This approach uses the bitwise XOR operator (`^`).

Unlike arithmetic swapping, XOR works directly with the binary representation of numbers.

To understand it, we first need to understand how XOR operates.

## Understanding the XOR Operator

XOR stands for **Exclusive OR**.

It compares two bits and returns:

- `1` when both bits are different.
- `0` when both bits are the same.

### XOR Truth Table

| A | B | A ^ B |
|:---:|:---:|:---:|
| 0 | 0 | 0 |
| 0 | 1 | 1 |
| 1 | 0 | 1 |
| 1 | 1 | 0 |

**Remember:**

```text
SAME      → 0
DIFFERENT → 1
```

## Java Code

```java
int a = 20;
int b = 30;

a = a ^ b;
b = a ^ b;
a = a ^ b;

System.out.println("a = " + a);
System.out.println("b = " + b);
```

## 🔍 Step-by-Step Binary Explanation

Let's convert our decimal numbers into binary.

```text
Decimal       Binary

  20       =  10100
  30       =  11110
```

### Step 1: `a = a ^ b`

Perform XOR between the original values.

```text
     a = 20  →  10100
     b = 30  →  11110
                 -----
     XOR     →  01010

     Decimal result = 10
```

Now:

```text
a = 10
b = 30
```

### Step 2: `b = a ^ b`

Now XOR the updated `a` with the original `b`.

```text
     a = 10  →  01010
     b = 30  →  11110
                 -----
     XOR     →  10100

     Decimal result = 20
```

Now:

```text
a = 10
b = 20
```

### Step 3: `a = a ^ b`

Perform XOR one more time.

```text
     a = 10  →  01010
     b = 20  →  10100
                 -----
     XOR     →  11110

     Decimal result = 30
```

Final values:

```text
a = 30
b = 20
```

### Complete XOR Dry Run

| Step | Operation | Binary Result | a | b |
|:---:|---|:---:|:---:|:---:|
| Initial | Original values | - | 20 | 30 |
| 1 | `a = a ^ b` | `01010` | 10 | 30 |
| 2 | `b = a ^ b` | `10100` | 10 | 20 |
| 3 | `a = a ^ b` | `11110` | 30 | 20 |

## Why Does XOR Swapping Work?

Three important XOR properties explain the entire technique.

**Property 1:**

```text
x ^ x = 0
```

A number XORed with itself produces zero.

**Property 2:**

```text
x ^ 0 = x
```

A number XORed with zero remains unchanged.

**Property 3:**

```text
x ^ y = y ^ x
```

XOR is commutative, meaning the operands can be exchanged.

It is also associative:

```text
(x ^ y) ^ y

= x ^ (y ^ y)

= x ^ 0

= x
```

This is the mathematical reason the original values can be recovered.

<details>
<summary><strong>🧠 Important Interview Question: Why can't we XOR the same variable?</strong></summary>

Consider:

```java
int a = 20;

a = a ^ a;
```

The result is:

```text
20 ^ 20 = 0
```

If both variables refer to the same storage location, the XOR swapping algorithm destroys the original value.

Therefore, XOR swapping requires two distinct storage locations.

</details>

---

# 4. Comparison of All Three Methods

| Feature | Temporary Variable | Addition/Subtraction | Bitwise XOR |
|---|:---:|:---:|:---:|
| Third variable | Yes | No | No |
| Uses arithmetic | No | Yes | No |
| Uses bitwise operators | No | No | Yes |
| Easy to understand | Yes | Moderate | Moderate |
| Integer overflow concern | No | Yes | No |
| Recommended for production | Yes | No | Generally no |

### Which Method Should You Use?

**1. Temporary Variable**

Best for real-world development.

- Easy to understand.
- Easy to maintain.
- No arithmetic overflow issue.

**2. Addition and Subtraction**

Best for understanding arithmetic operations and practising variable manipulation.

**3. Bitwise XOR**

Best for learning bitwise operators and understanding binary manipulation.

---

# 5. Practice Challenges

Test your understanding before checking the answers.

<details>
<summary><strong>Challenge 1 – Arithmetic Swapping</strong></summary>

Given:

```java
int a = 8;
int b = 13;

a = a + b;
```

What will be the value of `a`?

<details>
<summary>Show Answer</summary>

```text
a = 8 + 13

a = 21
```

Answer: **21**

</details>
</details>

<details>
<summary><strong>Challenge 2 – XOR Swapping</strong></summary>

Given:

```java
int a = 5;
int b = 7;

a = a ^ b;
```

What will be the value of `a`?

<details>
<summary>Show Answer</summary>

```text
5 = 0101
7 = 0111

    0101
  ^ 0111
  ------
    0010
```

Binary `0010` represents decimal `2`.

Answer: **2**

</details>
</details>

<details>
<summary><strong>Challenge 3 – Predict the Output</strong></summary>

```java
int a = 15;
int b = 25;

int temp = a;
a = b;
b = temp;

System.out.println(a + " " + b);
```

What will be printed?

<details>
<summary>Show Answer</summary>

```text
25 15
```

</details>
</details>

---

# 6. Complete Java Program

Below is a complete runnable example using the temporary-variable method.

Save the file as `NumberSwap.java`.

```java
public class NumberSwap {

    public static void main(String[] args) {

        int a = 20;
        int b = 30;

        System.out.println("Before Swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        // Swapping using a temporary variable

        int temp = a;
        a = b;
        b = temp;

        System.out.println("\nAfter Swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}
```

### Expected Output

```text
Before Swapping:
a = 20
b = 30

After Swapping:
a = 30
b = 20
```

To experiment with the other two approaches, replace the three swapping statements with the corresponding arithmetic or XOR implementation.

---

# 7. Key Takeaways

| Concept | What We Learned |
|---|---|
| Temporary Variable | Stores an original value temporarily. |
| Addition/Subtraction | Uses the sum to recover both original values. |
| Bitwise XOR | Uses reversible binary operations to exchange values. |

### Final Conclusion

All three approaches achieve the same result, but they use different underlying concepts.

**My recommendation:** Use the temporary-variable approach in actual Java development because readability and maintainability are more important than avoiding one extra variable.

The other two approaches are valuable exercises for understanding arithmetic and bitwise operators.

---

**Happy Coding! ☕**

*Java Fundamentals – Variables, Data Types and Operators*
