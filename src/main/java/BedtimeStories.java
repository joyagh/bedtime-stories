import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class BedtimeStories {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter story name: ");
        String fileName = input.next();

        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(fileName));

            String inputStream = bufferedReader.readLine();
            int inputNumber = 1;

            while (inputStream != null){
                System.out.println(inputNumber + " " + inputStream);
                inputNumber++;

                inputStream = bufferedReader.readLine();
            }

        }catch (IOException e){
            System.out.println("Error reading File");
        }
    }
}
