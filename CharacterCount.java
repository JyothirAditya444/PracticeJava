import java.util.Scanner;

public class CharacterCount {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter a word:");
        String str = input.nextLine();

        for(int i = 0; i < str.length(); i++) {

            char current = str.charAt(i);
            int count = 0;

            boolean alreadyPrinted = false;

            for(int k = 0; k < i; k++) {
                if(str.charAt(k) == current) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if(!alreadyPrinted) {

                for(int j = 0; j < str.length(); j++) {
                    if(str.charAt(j) == current) {
                        count++;
                    }
                }

                System.out.println(current + "-" + count);
            }
        }
    }
}