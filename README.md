# Character Type Validator (JavaBasics_Task_145_V0.1)

## 📖 Description
An educational project demonstrating character validation techniques in Java. It specifically focuses on identifying whether a given character belongs to the numeric digit category using the built-in utility methods of the Character wrapper class.

## 📋 Requirements Compliance
- **Task**: Check if character '7' is a digit.
- **Mechanism**: Use the `Character.isDigit(char)` method.
- **Goal**: Implement input validation for single-character numeric entries.

## 🚀 Architectural Stack
- Java 8+

## 🏗️ Implementation Details
The `Character` class provides several static methods to determine a character's category. The `isDigit()` method returns a boolean `true` if the specified character is a digit according to the Unicode standard, and `false` otherwise.

## 📋 Expected result
```text
Is the character a digit? true
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

public class Solution {
    public static void main(String[] args) {
        char ch = '7';

        boolean isDigit = Character.isDigit(ch);

        System.out.println("Is the character a digit? " + isDigit);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
