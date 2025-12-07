## ✅ Day 2 – Spring Dependency Injection & Annotations

Today I learned the fundamentals of **Dependency Injection (DI)** in Spring Boot and how Spring manages objects using annotations.

---

### 🔹 `@Component`
Marks a class as a **Spring Bean** so the Spring container creates and manages its instance automatically.

---

### 🔹 `@Autowired`
Used to inject dependencies automatically.

#### ✅ Field Injection
```java
@Autowired
Service service;
````

#### ✅ Setter Injection

```java
@Autowired
public void setService(Service service) {
    this.service = service;
}
```

#### ✅ Constructor Injection (BEST PRACTICE ✅)

```java
@Autowired
public MyClass(Service service) {
    this.service = service;
}
```

> Constructor injection is preferred because it makes dependencies mandatory and keeps classes immutable and testable.

---

### 🔹 `@Primary`

Used when **multiple implementations** of the same interface exist.

It tells Spring:

> “Use this implementation by default.”

```java
@Primary
@Component
public class CarService implements VehicleService { }
```

---

### 🔹 `@Qualifier`

Used to specify **exactly which bean** to inject when more than one option exists.

```java
@Autowired
@Qualifier("bikeService")
VehicleService service;
```

---

### 🧠 What I Understood

✅ `@Component` creates and registers beans
✅ `@Autowired` injects dependencies automatically
✅ Constructor injection is the safest approach
✅ `@Primary` resolves injection conflicts
✅ `@Qualifier` gives full control over which bean is injected
✅ Spring handles object creation and wiring behind the scenes

---

### 🎯 Key Concept

> **Dependency Injection = Objects do not create their dependencies — Spring provides them.**
> Teach me Day 3 🚀
```
