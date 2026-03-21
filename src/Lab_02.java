
import java.util.Scanner;
import java.util.Stack;
public class Lab_02 {

    public static void main(String[] args) {

        Stack<String> colors = new Stack<>();
        Scanner keyboard = new Scanner(System.in);

        for(int i = 0; i<=12; i++){
            System.out.println("What color peez did you remove");
            String pezcolor = keyboard.nextLine();
            colors.push(pezcolor);
        }

        System.out.println("The colors you inputed were " + colors);

        for(int i = 0; i == colors.size(); i++){
            if(colors.contains("Yellow") || colors.contains("yellow")){
                colors.pop(i);
            }else{
                continue;
            }
        }
        System.out.println("Please, tell me your name");
        System.out.println("The new color stack is" + colors);


    }
}
