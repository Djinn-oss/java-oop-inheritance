<div align="center">

# 🐾 Java OOP: Inheritance 2

**Переопределение методов и полиморфизм на примере зоопарка**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![OOP](https://img.shields.io/badge/OOP-Inheritance-2ea44f?style=for-the-badge)
![Polymorphism](https://img.shields.io/badge/Polymorphism-8A2BE2?style=for-the-badge)

</div>

---

## 🧬 Иерархия классов

```mermaid
classDiagram
    Animal <|-- Cat
    Animal <|-- Dog
    Animal <|-- Cow
    class Animal {
        -String name
        +getName() String
        +makeSound()
    }
    class Cat {
        +makeSound()
    }
    class Dog {
        +makeSound()
    }
    class Cow {
        +makeSound()
    }
```

## 📂 Структура

```text
src/Inheritance2/
├── redefinition.java   # переопределение makeSound()
└── Polymorphism.java   # массив Animal[] с разными животными
```

## ▶️ Запуск

```bash
javac -encoding utf-8 -d out src/Inheritance2/*.java
java -cp out Inheritance2.redefinition
java -cp out Inheritance2.Polymorphism
```

## 💬 Результат `Polymorphism`

```text
Барсик говорит: Мяу!
Рекс говорит: Гав!
Бурёнка говорит: Му!
Некто издаёт звук
```

## 📌 Что здесь изучено

| Тема | Где в коде |
|---|---|
| Наследование | `extends Animal` |
| Вызов конструктора родителя | `super(name)` |
| Переопределение | `@Override makeSound()` |
| Инкапсуляция | `private name` и `getName()` |
| Полиморфизм | `for (Animal animal : zoo)` |
