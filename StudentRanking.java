
import java.util.Scanner;

public class StudentRanking{
public static void main(String[] args) {

    Scanner input = new Scanner(System.in);
    System.out.print("Enter the number of students: ");
    int studentNumber = input.nextInt();
    String[] names = new String[studentNumber];
    int scores[] = new int[studentNumber];

    for(int i = 0; i< studentNumber; i++){
        System.out.print("Name "+ i+1 + ": ");
        names[i] = input.next();
        System.out.print("Score "+ i+1 + ": ");
        scores[i] = input.nextInt();
    }
    int tempScore;
    String tempName;
    for(int i = 0; i < studentNumber; i++){
        for(int j = i+1; j< studentNumber; j++){
            if (scores[j] < scores[i]){
                tempScore = scores[i];
                scores[i] = scores[j];
                scores[j] = tempScore;

                tempName = names[i];
                names[i] = names[j];
                names[j] = tempName;
            }   
        }
    }
   
    System.out.println("Student Ranking:");
    for(int i = 0; i < studentNumber; i++){
        System.out.println(names[i] + " scored: " + scores[i]);
    }
    input.close();

    }
}

