
import java.util.Scanner;
import java.util.Stack;
public class Lab_02 {

    public static void main(String[] args) {

        Stack<String> colors = new Stack<>();
        Scanner keyboard = new Scanner(System.in);

        for(int i = 0; i<12; i++){
            System.out.println("What color peez did you remove");
            String pezColor = keyboard.nextLine().toLowerCase();
            colors.push(pezColor);
        }

        System.out.println("The colors you inputed were " + colors);

        //Lambda Expression
        colors.removeIf(color -> color.equalsIgnoreCase("yellow"));

        System.out.println("The new color stack is" + colors);

        keyboard.close();
    }
}
