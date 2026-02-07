import java.util.Scanner;

public class concatListWithQuotesAndComma 
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        String in;

        System.out.println("end to stop");
        String str= "";
        while (!(in = scanner.nextLine()).equals("end")) {
            str+= "\""+in+"\""+","+"\n" ;
        }
        scanner.close();
        str = str.substring(0, str.length() - 2);
        System.out.println(str);


    }
}