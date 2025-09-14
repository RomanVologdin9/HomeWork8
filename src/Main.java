import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

// Класс Автомобиль с полями, свойствами и методами
class Car {
    // Поля класса с приватным доступом
    private String number;    // Номер автомобиля
    private String model;     // Модель
    private String color;     // Цвет
    private long mileage;     // Пробег
    private long cost;        // Стоимость

    // Конструктор класса
    public Car(String number, String model, String color, long mileage, long cost) {
        this.number = number;
        this.model = model;
        this.color = color;
        this.mileage = mileage;
        this.cost = cost;
    }

    // Геттеры и сеттеры для доступа к полям
    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public long getMileage() {
        return mileage;
    }

    public void setMileage(long mileage) {
        this.mileage = mileage;
    }

    public long getCost() {
        return cost;
    }

    public void setCost(long cost) {
        this.cost = cost;
    }

    // Переопределение метода toString для красивого вывода информации об автомобиле
    @Override
    public String toString() {
        return String.format("%-8s %-10s %-10s %-10d %d",
                number, model, color, mileage, cost);
    }
}

public class Main {
    public static void main(String[] args) {
        // Создаем список для хранения автомобилей
        List<Car> cars = new ArrayList<>();

        try {
            // Чтение данных из файла input.txt
            List<String> lines = Files.readAllLines(Paths.get("input.txt"));

            // Обработка каждой строки файла
            for (String line : lines) {
                // Разделяем строку по символу '|'
                String[] parts = line.split("\\|");

                // Проверяем, что в строке достаточно данных
                if (parts.length == 5) {
                    // Создаем новый объект Car и добавляем его в список
                    Car car = new Car(
                            parts[0].trim(),           // Номер
                            parts[1].trim(),           // Модель
                            parts[2].trim(),           // Цвет
                            Long.parseLong(parts[3].trim()),  // Пробег
                            Long.parseLong(parts[4].trim())   // Стоимость
                    );
                    cars.add(car);
                }
            }

            // Вывод информации об автомобилях в консоль и файл
            StringBuilder output = new StringBuilder();
            output.append("Автомобили в базе:\n");
            output.append("Number Model Color Mileage Cost\n");

            for (Car car : cars) {
                output.append(car.toString()).append("\n");
            }

            // Задание 1: Номера автомобилей с заданным цветом или нулевым пробегом
            String colorToFind = "Black";
            long mileageToFind = 0L;

            output.append("\nНомера автомобилей по цвету или пробегу: ");
            String numbers = cars.stream()
                    .filter(c -> colorToFind.equals(c.getColor()) || c.getMileage() == mileageToFind)
                    .map(Car::getNumber)
                    .collect(Collectors.joining(" "));
            output.append(numbers).append("\n");

            // Задание 2: Количество уникальных моделей в ценовом диапазоне
            long n = 700_000L;
            long m = 800_000L;
            long uniqueModelsCount = cars.stream()
                    .filter(c -> c.getCost() >= n && c.getCost() <= m)
                    .map(Car::getModel)
                    .distinct()
                    .count();
            output.append("Уникальные автомобили: ").append(uniqueModelsCount).append(" шт.\n");

            // Задание 3: Цвет автомобиля с минимальной стоимостью
            String minCostColor = cars.stream()
                    .min(Comparator.comparingLong(Car::getCost))
                    .map(Car::getColor)
                    .orElse("Не найден");
            output.append("Цвет автомобиля с минимальной стоимостью: ").append(minCostColor).append("\n");

            // Задание 4: Средняя стоимость искомой модели
            String modelToFind = "Toyota";
            double averageCost = cars.stream()
                    .filter(c -> modelToFind.equals(c.getModel()))
                    .mapToLong(Car::getCost)
                    .average()
                    .orElse(0.0);
            output.append(String.format("Средняя стоимость модели %s: %.2f\n", modelToFind, averageCost));

            // Проверка для несуществующей модели
            String nonExistentModel = "Volvo";
            double nonExistentAverage = cars.stream()
                    .filter(c -> nonExistentModel.equals(c.getModel()))
                    .mapToLong(Car::getCost)
                    .average()
                    .orElse(0.0);
            output.append(String.format("Средняя стоимость модели %s: %.2f\n", nonExistentModel, nonExistentAverage));

            // Вывод в консоль
            System.out.println(output.toString());

            // Запись результатов в файл
            Files.write(Paths.get("output.txt"), output.toString().getBytes());

        } catch (IOException e) {
            // Обработка ошибок ввода-вывода
            System.err.println("Ошибка при работе с файлами: " + e.getMessage());
            e.printStackTrace();
        }
    }
}