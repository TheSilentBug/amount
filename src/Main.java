//۵ عدد از ورودی گرفته و میانگین را حساب کند
//وارد کردن کتابخانه‌های لازم
import java.util.Scanner;
import java.text.MessageFormat;
public class Main {

    public static void main(String[] args) {
      System.out.println("Welcome to Java!");
      Scanner input = new Scanner(System.in);
      //تعریف متغیرها
      int [] numbers = new int[5];
      int total = 0;
      double average ;
      //دریافت اعداد
      for (int i = 0; i < numbers.length; i++) {
          System.out.print("Enter number: ");
          numbers[i] = input.nextInt();
      }
      // محاسبه مجموع
      for (int i = 0; i < numbers.length; i++) {
          total += numbers[i];
      }
      // محاسبه میانگین و نمایش
      average = total /(double) numbers.length;
        System.out.println(MessageFormat.format("Average number: {0}", average));

    }

}