package ru.vsu.cs.oop26.g14.badikov_s_a.text_file_comparator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Objects;

public class FileComparator {
    public int compare(String file1, String file2) throws IOException {
        List<String> lines1 = Files.readAllLines(Paths.get(file1));
        List<String> lines2 = Files.readAllLines(Paths.get(file2));
        int size = Math.max(lines1.size(), lines2.size());
        int count =0;

        for (int i = 0; i < size; i++){
            String line1 = i < lines1.size() ? lines1.get(i) : null;
            String line2 = i < lines2.size() ? lines2.get(i) : null;
            if (!Objects.equals(line1, line2)) {
                System.out.println("Строка " + (i + 1));
                System.out.println("  Файл 1: " + show(line1));
                System.out.println("  Файл 2: " + show(line2));
                count++;
            }
        }
        return count;
    }
    private String show(String line){
        return line == null ? "(строка отсутствует)" : "\"" + line + "\"";
    }
}