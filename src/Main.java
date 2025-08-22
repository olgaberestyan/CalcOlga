import java.util.*;

class RomanConverter {
    private static final Map<String, Integer> romanToInt = new HashMap<>();
    private static final TreeMap<Integer, String> intToRoman = new TreeMap<>();

    static {
        romanToInt.put("I", 1);
        romanToInt.put("II", 2);
        romanToInt.put("III", 3);
        romanToInt.put("IV", 4);
        romanToInt.put("V", 5);
        romanToInt.put("VI", 6);
        romanToInt.put("VII", 7);
        romanToInt.put("VIII", 8);
        romanToInt.put("IX", 9);
        romanToInt.put("X", 10);

        intToRoman.put(1, "I");
        intToRoman.put(4, "IV");
        intToRoman.put(5, "V");
        intToRoman.put(9, "IX");
        intToRoman.put(10, "X");
        intToRoman.put(40, "XL");
        intToRoman.put(50, "L");
        intToRoman.put(90, "XC");
        intToRoman.put(100, "C");
    }

    public static boolean isRoman(String value) {
        return romanToInt.containsKey(value);
    }

    public static int toArabic(String roman) {
        Integer value = romanToInt.get(roman);
        if (value == null) {
            throw new IllegalArgumentException("Недопустимое римское число: " + roman);
        }
        return value;
    }

    public static String toRoman(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException("В римской системе нет нуля или отрицательных чисел");
        }
        int key = intToRoman.floorKey(number);
        if (number == key) {
            return intToRoman.get(number);
        }
        return intToRoman.get(key) + toRoman(number - key);
    }
}

class Calculator {
    public static int calculate(int num1, int num2, String operator) {
        switch (operator) {
            case "+": return num1 + num2;
            case "-": return num1 - num2;
            case "*": return num1 * num2;
            case "/":
                if (num2 == 0) {
                    throw new ArithmeticException("Деление на ноль");
                }
                return num1 / num2;
            default:
                throw new IllegalArgumentException("Неизвестный оператор: " + operator);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите выражение, разделяя пробелами (например: 8 + 3 или III + IV): ");
        String input = scanner.nextLine().trim();

        String[] parts = input.split(" ");
        if (parts.length != 3) {
            System.out.println("Ошибка: формат ввода — число оператор число");
            return;
        }

        String first = parts[0];
        String operator = parts[1];
        String second = parts[2];

        boolean isRoman = RomanConverter.isRoman(first) && RomanConverter.isRoman(second);
        boolean isArabic = first.matches("\\d+") && second.matches("\\d+");

        if (!isRoman && !isArabic) {
            System.out.println("Ошибка: числа должны быть либо оба арабские (1-10), либо оба римские (I-X)");
            return;
        }

        int num1 = isRoman ? RomanConverter.toArabic(first) : Integer.parseInt(first);
        int num2 = isRoman ? RomanConverter.toArabic(second) : Integer.parseInt(second);

        if (num1 < 1 || num1 > 10 || num2 < 1 || num2 > 10) {
            System.out.println("Ошибка: числа должны быть в диапазоне от 1 до 10 включительно");
            return;
        }

        try {
            int result = Calculator.calculate(num1, num2, operator);

            if (isRoman) {
                if (result <= 0) {
                    System.out.println("Ошибка: в римской системе нет нуля или отрицательных чисел");
                    return;
                }
                System.out.println("Результат: " + RomanConverter.toRoman(result));
            } else {
                System.out.println("Результат: " + result);
            }
        } catch (ArithmeticException | IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}