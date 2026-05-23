## Using lambda in collections and streams.

### 1. Lambda Expressions and Collections

Let's recall what collection processing looked like before lambda expressions. Let's say we have a list of strings and want to print them to the screen:

```java
List<String> list = Arrays.asList("cat", "dog", "hedgehog");

    for (String s : list) {
        System.out.println(s);
    }
```

It's simple, but if we want, for example, to remove all empty strings from the list, we have to write a conditional loop and sometimes use an iterator (otherwise we'll get a ConcurrentModificationException). Or, say, sorting by string length:

```java
Collections.sort(list, new Comparator<String>() {
    @Override
    public int compare(String a, String b) {
        return a.length() - b.length();
    }
});
```

Even for such a simple task, it's already 5 lines of code and a bunch of "noisy" parentheses. How can we optimize it? You already know the answer: lambda expressions.

#### Using Lambda Expressions in Collection Methods

Since Java 8, collection interfaces have new methods that accept functional interfaces, meaning we can pass lambda expressions to them. Here are the most popular ones:

- forEach(Consumer<T> action)
- removeIf(Predicate<T> filter)
- sort(Comparator<T> c)
- replaceAll(UnaryOperator<T> operator)

#### Example: forEach

Print all elements of a list (old way):

```java
    for (String s : list) {
        System.out.println(s);
    }
```

Now – with a lambda:

```java
    list.forEach(s -> System.out.println(s));
```

Or even shorter, if you want to play "Java guru":

```java
    list.forEach(System.out::println); // method reference, we'll discuss it later
```

#### Example: removeIf

Remove all empty strings from a list:

```java
List<String> animals = new ArrayList<>(Arrays.asList("cat", "", "dog", "hedgehog", ""));
    animals.removeIf(s -> s.isEmpty());
    System.out.println(animals); // [cat, dog, hedgehog]
```

#### Example: sort

Sorting a list by string length:

```java
List<String> animals = Arrays.asList("cat", "dog", "hedgehog", "elephant");
    animals.sort((a, b) -> a.length() - b.length());
    System.out.println(animals); // [hedgehog, cat, dog, elephant]
```

#### Example: replaceAll

Convert all strings to uppercase:

```java
List<String> animals = new ArrayList<>(Arrays.asList("cat", "dog", "hedgehog"));
    animals.replaceAll(s -> s.toUpperCase());
    System.out.println(animals); // [CAT, DOG, HEDGEHOG]
```

### 2. Stream API and Lambda Expressions

The release of Java 8 introduced the **Stream API**—a powerful tool for processing collections in a functional style. Streams allow you to filter, transform, sort, and assemble collections using method chaining. And all these methods accept lambda expressions!

**Important:** A full analysis of the **Stream API** will come later; for now, here are just basic examples to help you understand the role of lambdas.

#### Example: Filtering

Retain only strings longer than 3 characters:

```java
    List<String> animals = Arrays.asList("cat", "elephant", "hedgehog", "crocodile");
    animals.stream()
    .filter(s -> s.length() > 3)
    .forEach(System.out::println); // elephant, crocodile
```

#### Example: Mapping

Make all strings uppercase:

```java
    List<String> animals = Arrays.asList("cat", "elephant", "hedgehog");
    List<String> upper = animals.stream()
        .map(s -> s.toUpperCase())
        .collect(Collectors.toList());
        System.out.println(upper); // [CAT, ELEPHANT, HEDGEHOG]
```

#### Example: Sorting

Get a list sorted by length (without changing the original):

```java
    List<String> animals = Arrays.asList("cat", "elephant", "hedgehog", "crocodile");
    List<String> sorted = animals.stream()
        .sorted((a, b) -> a.length() - b.length())
        .collect(Collectors.toList());
        System.out.println(sorted); // [hedgehog, cat, elephant, crocodile]
```

### 3. Comparison with Anonymous Classes

Let's compare how the same code would look with an anonymous class and a lambda.

#### Sorting by string length

**Anonymous class:**

```java
    animals.sort(new Comparator<String>() {
        @Override
        public int compare(String a, String b) {
            return a.length() - b.length();
        }
    });
```

**Lambda expression:**

```java
    animals.sort((a, b) -> a.length() - b.length());
```

**Output:**

A lambda expression saves a ton of lines and makes code more readable. Fewer parentheses, less noise—more substance!

#### Removing Empty Strings

**Anonymous Class:**

```java
    animals.removeIf(new Predicate<String>() {
        @Override
        public boolean test(String s) {
            return s.isEmpty();
        }
    });
```

**Lambda Expression:**

```java
animals.removeIf(s -> s.isEmpty());
```

### 4. Practice: Short Tasks with Lambda Expressions

Let's try applying lambda expressions in a mini-program for working with a list of users.

#### Example 1: Filtering users by age

```java
class User { 
    String name; 
    int age; 
    User(String name, int age) { 
        this.name = name; 
        this.age = age; 
    } 
    @Override 
    public String toString() { 
        return name + " (" + age + ")"; 
    }
}

List<User> users = Arrays.asList( 
    new User("Alice", 17), 
    new User("Bob", 25), 
    new User("Charlie", 15)
    );

    users.stream() 
        .filter(u -> u.age >= 18) 
        .forEach(System.out::println); // Bob (25)
```

#### Example 2: Sorting users by name

```java
List<User> users = Arrays.asList(
    new User("Alice", 17),
    new User("Bob", 25),
    new User("Charlie", 15)
    );

    users.sort((u1, u2) -> u1.name.compareTo(u2.name));
    System.out.println(users);
    // [Alice (17), Bob (25), Charlie (15)]
```

#### Example 3: Converting a list of users to a list of names

```java
List<String> names = users.stream()
    .map(u -> u.name)
    .collect(Collectors.toList());
    System.out.println(names); // [Alice, Bob, Charlie]
```

#### Example 4: Remove all minors

```java
List<User> users = new ArrayList<>(Arrays.asList(
    new User("Alice", 17),
    new User("Bob", 25),
    new User("Charlie", 15)
    ));

    users.removeIf(u -> u.age < 18);
    System.out.println(users); // [Bob (25)]
```

### 5. Useful nuances

#### Features: scope and "effectively final" variables

A lambda expression can use variables from an outer method, but only if they are final or "effectively final" (that is, they are not modified after initialization).

```java
    int minAge = 18;
    users.stream()
        .filter(u -> u.age >= minAge)
        .forEach(System.out::println);
```

If you try to change minAge after using it in a lambda, the compiler will generate an error.

#### Table: Basic collection and stream methods with lambda expressions

| **Collection/Stream Method** | **What it does** | **Lambda Expression Type** | **Example** |
| --- | --- | --- | --- |
| `forEach(Consumer<T>)` | For each element | `x -> ...` | `list.forEach(s -> ...)` |
| `removeIf(Predicate<T>)` | Removes elements based on a condition | `x -> ...` | `list.removeIf(s -> ...)` |
| `sort(Comparator<T>)` | Sorts elements | `(a, b) -> ...` | `list.sort((a, b) -> ...)` |
| `replaceAll(UnaryOperator<T>)` | Replaces each element | `x -> ...` | `list.replaceAll(s -> ...)` |
| `filter(Predicate<T>)` | Filters a stream | `x -> ...` | `stream.filter(s -> ...)` |
| `map(Function<T, R>)` | Transforms elements | `x -> ...` | `stream.map(s -> ...)` |
| `forEach(Consumer<T>)` | Iterate over a stream | `x -> ...` | `stream.forEach(s -> ...)` |
| `sorted(Comparator<T>)` | Sort a stream | `(a, b) -> ...` | `stream.sorted((a, b) -> ...)` |

### 6. Common Mistakes

**Mistake №1: The lambda is too long.** If you already have 5 lines of code inside a lambda expression, including conditions, loops, and try-catch statements, you should probably move this code into a separate method. Lambdas are good for short logic.

**Mistake №2: Using mutable variables.** If you try to modify a variable from an external method (for example, a counter) inside a lambda, the compiler won't let you. The variable must be final or effectively final.

**Mistake №3: Forgetting that collection/stream methods don't always modify the original collection.** For example, stream().filter(...) doesn't modify the original list, but returns a new stream. If you want to get a collection, use collect(Collectors.toList()).

**Mistake №4: Lambda expression is not a valid type.** If a method accepts, for example, a Comparator<T>, and you try to pass a lambda with one parameter (instead of two), you'll get a compilation error.

**Mistake №5: Nested lambdas make your code less readable.** If you have a chain of map, filter, and forEach, and each lambda contains another lambda, the code becomes unreadable. In such cases, it's better to break the expressions into separate steps or move parts into methods.
