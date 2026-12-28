package Inheritance2;

public class Polymorphism {
    public static void main(String[] args) {
        // Один тип ссылки (Animal), но у каждого объекта своя реализация
        Animal[] zoo = {
                new Cat("Барсик"),
                new Dog("Рекс"),
                new Cow("Бурёнка"),
                new Animal("Некто")
        };

        for (Animal animal : zoo) {
            animal.makeSound();
        }
    }

    static class Cow extends Animal {
        Cow(String name) {
            super(name);
        }

        @Override
        public void makeSound() {
            System.out.println(getName() + " говорит: Му!");
        }
    }
}
