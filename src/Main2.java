import java.io.BufferedReader;
import java.io.FileReader;

public class Main2 {

    public static void main(String[] args) {

        try (BufferedReader reader = new BufferedReader(new FileReader("figures.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                try {
                    Shape shape = createShape(line);

                    System.out.printf(
                            "Фигура: %s | Площадь: %.2f | Периметр/длина окружности: %.2f%n",
                            line,
                            shape.getArea(),
                            shape.getPerimeter()
                    );

                } catch (Exception e) {
                    System.out.println("Ошибка в строке: " + line);
                    System.out.println("Причина: " + e.getMessage());
                }
            }

        } catch (Exception e) {
            System.out.println("Ошибка при чтении файла.");
            e.printStackTrace();
        }
    }

    private static Shape createShape(String line) {

        String[] data = line.split(" ");

        String figureType = data[0].toLowerCase();

        switch (figureType) {

            case "circle":
                if (data.length != 2) {
                    throw new IllegalArgumentException("Для круга нужен один параметр: радиус.");
                }

                double radius = Double.parseDouble(data[1]);

                return new Circle(radius);

            case "square":
                if (data.length != 2) {
                    throw new IllegalArgumentException("Для квадрата нужен один параметр: сторона.");
                }

                double side = Double.parseDouble(data[1]);

                return new Square(side);

            case "rectangle":
                if (data.length != 3) {
                    throw new IllegalArgumentException("Для прямоугольника нужны два параметра: ширина и высота.");
                }

                double width = Double.parseDouble(data[1]);
                double height = Double.parseDouble(data[2]);

                return new Rectangle(width, height);

            default:
                throw new IllegalArgumentException("Неизвестный тип фигуры.");
        }
    }
}