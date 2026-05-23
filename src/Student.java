public class Student {

    private String name;
    private int age;
    private Gender gender;

    // Обычный конструктор без параметров
    public Student() {
    }

    // Конструктор с параметрами
    public Student(String name, int age, Gender gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    // Геттер для имени
    public String getName() {
        return name;
    }

    // Геттер для возраста
    public int getAge() {
        return age;
    }

    // Геттер для пола
    public Gender getGender() {
        return gender;
    }

    // Метод для записи студента в файл в виде строки
    @Override
    public String toString() {
        return name + "," + age + "," + gender;
    }

    // Билдер
    public static class Builder {

        private String name;
        private int age;
        private Gender gender;

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setAge(int age) {
            this.age = age;
            return this;
        }

        public Builder setGender(Gender gender) {
            this.gender = gender;
            return this;
        }

        public Student build() {
            return new Student(name, age, gender);
        }
    }
}
