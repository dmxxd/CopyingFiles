import java.io.*;

public class Main {
    // Метод для копирования содержимого текстового файла
    public static void copyTextFile(String srcPath, String dstPath) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(srcPath));
             BufferedWriter writer = new BufferedWriter(new FileWriter(dstPath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }
        }
    }

    public static void main(String[] args) {
        // Исходные и целевые файлы для копирования
        String src1 = "file1.txt";
        String dst1 = "copy_file1.txt";
        String src2 = "file2.txt";
        String dst2 = "copy_file2.txt";

        // Последовательное копирование
        long startSeq = System.nanoTime();
        try {
            copyTextFile(src1, dst1);
            copyTextFile(src2, dst2);
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }
        long endSeq = System.nanoTime();

        // Расчёт и вывод времени выполнения
        double timeSeq = (endSeq - startSeq) / 1_000_000_000.0;
        System.out.printf("Последовательное копирование: %.3f сек.%n", timeSeq);

        // Параллельное копирование
        Thread t1 = new Thread(() -> {
            try {
                copyTextFile(src1, "par_" + dst1);
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        });

        Thread t2 = new Thread(() -> {
            try {
                copyTextFile(src2, "par_" + dst2);
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        });

        // Измерение времени параллельного выполнения
        long startPar = System.nanoTime();
        t1.start();
        t2.start();
        
        try {
            t1.join(); // Ожидание завершения первого потока
            t2.join(); // Ожидание завершения второго потока
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        long endPar = System.nanoTime();

        double timePar = (endPar - startPar) / 1_000_000_000.0;
        System.out.printf("Параллельное копирование: %.3f сек.%n", timePar);
    }
}

