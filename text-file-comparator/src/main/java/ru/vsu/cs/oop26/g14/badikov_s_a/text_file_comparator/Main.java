package ru.vsu.cs.oop26.g14.badikov_s_a.text_file_comparator;

import java.io.IOException;
import java.nio.file.InvalidPathException;

public class Main {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Укажите пути к двум текстовым файлам.");
            System.err.println("Пример: java -jar target/text-file-comparator-1.0-SNAPSHOT.jar examples/first.txt examples/second.txt");
            System.exit(2);
        }

        try {
            FileComparator comparator = new FileComparator();
            int count = comparator.compare(args[0], args[1]);

            if (count == 0) {
                System.out.println("Файлы совпадают.");
            } else {
                System.out.println("Количество различий: " + count);
                System.exit(1);
            }
        } catch (IOException | InvalidPathException e) {
            System.err.println("Ошибка чтения. Проверьте пути к файлам и кодировку UTF-8.");
            System.err.println(e.getMessage());
            System.exit(2);
        }
    }
}