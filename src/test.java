import java.util.ArrayList;
import java.util.List;

public class test {
    public static void main(String[] args) {
//        print no 1-100
//        if number is mutiple of 3  need to print three
//        if number is mutiple of 5 need to print five
//        if number is mutiple of 3 and 5 need to print three&five
//        if not print the number

//o/p
//        1,2,Three,4,Five,Three,14,Three & Five,16


        for(int i=1;i<=100;i++){
            if(i%3==0&&i%5==0){
                System.out.println("Three & Five");
            } else if (i%3==0) {
                System.out.println("Three");
            } else if (i%5==0) {
                System.out.println("Five");
            }else System.out.println(i);
        }
    }
}
