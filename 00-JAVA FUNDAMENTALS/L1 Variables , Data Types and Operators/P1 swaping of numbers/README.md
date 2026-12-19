# Java Number Swapping --- 3 Ways

A visual, step-by-step guide to swapping two integer values in Java.

> **Goal:** Start with `a = 20` and `b = 30`, then finish with `a = 30`
> and `b = 20`.

## Contents

-   [1. Swap using a temporary
    variable](#1-swap-using-a-temporary-variable)
-   [2. Swap using addition and
    subtraction](#2-swap-using-addition-and-subtraction)
-   [3. Swap using bitwise XOR](#3-swap-using-bitwise-xor)
-   [Compare the three methods](#compare-the-three-methods)
-   [Try it yourself](#try-it-yourself)

------------------------------------------------------------------------

## The starting point

``` java
int a = 20;
int b = 30;
```

``` text
 a ──► 20          b ──► 30
```

We want to exchange the values without losing either original number.

## 1. Swap using a temporary variable

This is the clearest and most commonly recommended approach.

### Code

``` java
int a = 20;
int b = 30;

int temp = a;  // Save the original value of a
a = b;         // Copy b into a
b = temp;      // Put the saved value into b

System.out.println("a = " + a);
System.out.println("b = " + b);
```

### Visual walkthrough

  Step    Statement      `a`   `b`   `temp`
  ------- ------------ ----- ----- --------
  Start   ---             20    30      ---
  1       `temp = a`      20    30       20
  2       `a = b`         30    30       20
  3       `b = temp`      30    20       20

``` text
Before:       temp = a       a = b         b = temp

 a = 20       temp = 20      a = 30        b = 20
 b = 30       b = 30         b = 30        a = 30
```

**Why it works:** `temp` protects the original value of `a` before `a`
is overwritten.

```{=html}
<details>
```
```{=html}
<summary>
```
`<strong>`{=html}Think about it`</strong>`{=html} --- What would happen
if we wrote `<code>`{=html}a = b`</code>`{=html} first?
```{=html}
</summary>
```
The original value of `a` (20) would be lost. Both variables would
contain 30, so we would no longer know what value should be placed into
`b`.
```{=html}
</details>
```

------------------------------------------------------------------------

## 2. Swap using addition and subtraction

This method uses arithmetic operations and does not declare a third
variable.

### Code

``` java
int a = 20;
int b = 30;

a = a + b;  // a = 50
b = a - b;  // b = 20
a = a - b;  // a = 30

System.out.println("a = " + a);
System.out.println("b = " + b);
```

### Visual walkthrough

  Step    Calculation                 `a`   `b`
  ------- ------------------------- ----- -----
  Start   ---                          20    30
  1       `a = a + b` → `20 + 30`      50    30
  2       `b = a - b` → `50 - 30`      50    20
  3       `a = a - b` → `50 - 20`      30    20

``` text
Start             Step 1             Step 2             Step 3
a = 20            a = 50             a = 50             a = 30
b = 30            b = 30             b = 20             b = 20
                  └─ 20 + 30         └─ 50 - 30         └─ 50 - 20
```

**The idea:** 1. Add both values and store the total in `a`. 2. Subtract
the old `b` from the total to recover the old `a` in `b`. 3. Subtract
the new `b` from the total to recover the old `b` in `a`.

```{=html}
<details>
```
```{=html}
<summary>
```
`<strong>`{=html}Important limitation`</strong>`{=html} --- Can addition
overflow?
```{=html}
</summary>
```
Yes. Java `int` has a fixed range. If `a + b` exceeds that range, the
result overflows and this swap will not work as intended. For that
reason, this is not the safest general-purpose approach.
```{=html}
</details>
```

------------------------------------------------------------------------

## 3. Swap using bitwise XOR

XOR is written with the caret symbol: `^`.

For each pair of bits, XOR gives `1` when the bits are different and `0`
when they are the same.

### XOR truth table

    First bit   Second bit   Result
  ----------- ------------ --------
            0            0        0
            0            1        1
            1            0        1
            1            1        0

**Memory tip:** Same → `0`; different → `1`.

### Code

``` java
int a = 20;
int b = 30;

a = a ^ b;
b = a ^ b;
a = a ^ b;

System.out.println("a = " + a);
System.out.println("b = " + b);
```

### Visual walkthrough with binary values

For a compact illustration, write the values using five bits:

``` text
20 = 10100
30 = 11110
```

  Step    Operation     Binary calculation          Decimal result   `a`   `b`
  ------- ------------- ------------------------- ---------------- ----- -----
  Start   ---           ---                                    ---    20    30
  1       `a = a ^ b`   `10100 ^ 11110 = 01010`                 10    10    30
  2       `b = a ^ b`   `01010 ^ 11110 = 10100`                 20    10    20
  3       `a = a ^ b`   `01010 ^ 10100 = 11110`                 30    30    20

### Why does XOR swapping work?

Three useful XOR identities explain the trick:

``` text
x ^ x = 0
x ^ 0 = x
x ^ y = y ^ x
```

XOR is also associative, so:

``` text
(x ^ y) ^ y
= x ^ (y ^ y)
= x ^ 0
= x
```

Now follow the three assignments:

1.  `a = a ^ b` stores a combined bit pattern in `a`.
2.  `b = a ^ b` cancels the original `b` from that pattern, leaving the
    original `a` in `b`.
3.  `a = a ^ b` cancels the original `a` from the pattern, leaving the
    original `b` in `a`.

**Important:** XOR swapping requires two distinct variables. If both
expressions refer to the same storage location, the value becomes zero.
It is also less readable than using a temporary variable.

------------------------------------------------------------------------

## Compare the three methods

  ----------------------------------------------------------------------------
  Method                 Uses a third      Main idea         Main caution
                         variable?                           
  ---------------------- ----------------- ----------------- -----------------
  Temporary variable     Yes               Save one value,   Uses one extra
                                           then exchange     variable

  Addition/subtraction   No                Use the sum to    Integer overflow
                                           recover each      
                                           value             

  XOR                    No                Use reversible    Less readable;
                                           bitwise           variables must be
                                           operations        distinct
  ----------------------------------------------------------------------------

### Which should you use?

-   **Real projects:** Prefer the temporary-variable method. It is
    simple and easy for another developer to understand.
-   **Learning arithmetic:** Try addition/subtraction to understand how
    values can be recovered from a sum.
-   **Learning bitwise operators or interview practice:** Understand XOR
    swapping and its identities.

------------------------------------------------------------------------

## Try it yourself

Change the starting values in each program and predict the final values
before running it.

```{=html}
<details>
```
```{=html}
<summary>
```
`<strong>`{=html}Challenge 1`</strong>`{=html} --- Arithmetic swap
```{=html}
</summary>
```
If `a = 8` and `b = 13`, what is the value of `a` after the first
statement `a = a + b`?

```{=html}
<details>
```
```{=html}
<summary>
```
Show answer
```{=html}
</summary>
```
`a = 21`, because `8 + 13 = 21`.
```{=html}
</details>
```
```{=html}
</details>
```
```{=html}
<details>
```
```{=html}
<summary>
```
`<strong>`{=html}Challenge 2`</strong>`{=html} --- XOR swap
```{=html}
</summary>
```
If `a = 5` and `b = 7`, what is the value of `a` after `a = a ^ b`?

``` text
5 = 0101
7 = 0111
    ----
XOR 0010 = 2
```

```{=html}
<details>
```
```{=html}
<summary>
```
Show answer
```{=html}
</summary>
```
`a = 2` (and `b` remains `7` at this step).
```{=html}
</details>
```
```{=html}
</details>
```

------------------------------------------------------------------------

## Complete runnable Java example

Save this as `NumberSwap.java`:

``` java
public class NumberSwap {
    public static void main(String[] args) {
        int a = 20;
        int b = 30;

        System.out.println("Before swapping: a = " + a + ", b = " + b);

        // Choose ONE method at a time.
        // Method 1: Temporary variable
        int temp = a;
        a = b;
        b = temp;

        System.out.println("After swapping:  a = " + a + ", b = " + b);
    }
}
```

Expected output:

``` text
Before swapping: a = 20, b = 30
After swapping:  a = 30, b = 20
```

To test the other methods, reset `a` and `b` to their original values
and replace the three temporary-variable statements with the
corresponding method above.

------------------------------------------------------------------------

**Key takeaway:** All three methods exchange two values. The
temporary-variable method is usually the best choice for production
code; arithmetic and XOR swaps are useful learning exercises.
