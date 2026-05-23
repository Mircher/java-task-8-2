import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Иван", 20, Gender.MALE));
        students.add(new Student("Анна", 19, Gender.FEMALE));
        students.add(new Student("Мария", 21, Gender.FEMALE));

        students.add(
                new Student.Builder()
                        .setName("Петр")
                        .setAge(22)
                        .setGender(Gender.MALE)
                        .build()
        );

        try (PrintWriter writer = new PrintWriter("students.txt")) {

            for (Student student : students) {
                writer.println(student);
            }

            System.out.println("Список студентов записан в файл.");

        } catch (Exception e) {
            System.out.println("Ошибка при записи в файл.");
            e.printStackTrace();
        }

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите пол для поиска MALE или FEMALE: ");
        String input = scanner.nextLine();

        Gender searchGender = Gender.valueOf(input);

        System.out.println("Студенты выбранного пола:");

        try (BufferedReader reader = new BufferedReader(new FileReader("students.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                String name = data[0];
                int age = Integer.parseInt(data[1]);
                Gender gender = Gender.valueOf(data[2]);

                if (gender == searchGender) {
                    System.out.println(name + " " + age + " " + gender);
                }
            }

        } catch (Exception e) {
            System.out.println("Ошибка при чтении из файла.");
            e.printStackTrace();
        }
    }
}
