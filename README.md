# Data Mapper in Kotlin

**Pattern type:** Enterprise application architecture (persistence).

Map a row of string columns to a customer and back. The domain object has no dependency on column names.

## Design tradeoff

Schema conversions are isolated in one class. Schema changes require keeping both mapping directions in sync.

## Big O complexity

With two fixed columns and integer-width IDs, mapping uses O(1) expected time and space, sharing the name string.

## Run the example and tests

With the Kotlin/JVM command-line compiler and a JDK installed, run

```sh
kotlinc DataMapperExample.kt PatternTest.kt -d example.jar
kotlin -classpath example.jar DataMapperExampleKt
kotlin -classpath example.jar PatternTest
```

Example output

```text
Ada
```
