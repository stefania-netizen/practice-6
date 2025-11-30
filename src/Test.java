public class Test {
    public static void main(String[] args) {
        // Тестирование задания 1-3
        System.out.println("=== Тестирование MovableRectangle ===");
        MovableRectangle rect = new MovableRectangle(0, 0, 2, 2, 1, 1);
        System.out.println("Скорости точек совпадают: " + rect.speedTest());
        rect.moveRight();
        rect.moveDown();
        System.out.println(rect);

        // Тестирование задания 4-5
        System.out.println("\n=== Тестирование MathFunc ===");
        MathFunc mathFunc = new MathFunc();
        System.out.println("2^3 = " + mathFunc.power(2, 3));
        System.out.println("|3 + 4i| = " + mathFunc.complexModulus(3, 4));
        System.out.println("Длина окружности радиуса 5: " + mathFunc.circleLength(5));

        // Тестирование задания 6
        System.out.println("\n=== Тестирование ProcessStrings ===");
        ProcessStrings stringProcessor = new ProcessStrings();
        String testString = "HelloWorld";
        System.out.println("Длина строки: " + stringProcessor.countChars(testString));
        System.out.println("Символы на нечетных позициях: " + stringProcessor.oddPositionChars(testString));
        System.out.println("Инвертированная строка: " + stringProcessor.reverseString(testString));

        // Тестирование задания 7-9
        System.out.println("\n=== Тестирование Printable ===");
        Printable[] printables = {
                new Book("Война и мир", "Л.Н. Толстой", 1869),
                new Magazine("Наука и жизнь"),
                new Book("1984", "Дж. Оруэлл", 1949),
                new Magazine("Компьютерра")
        };

        System.out.println("Все книги:");
        Book.printBooks(printables);

        System.out.println("\nВсе журналы:");
        Magazine.printMagazines(printables);
    }
}