//یک برنامه بنویس که از کاربر عدد بگیره و تا وقتیکه عدد صفر وارد نشده، تعداد دفعات ورودی را بشمارد
import java.util.Scanner;
public class CountNumber{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number:");

        int counter = 0;
        boolean flag = true;
        while (flag){
            int inp = sc.nextInt();
            if (inp != 0){
                counter++;
            }else {
                flag = false;
            }
        }
       
    }
}








