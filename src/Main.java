import java.util.Scanner;
void main() {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Please enter your political party affiliation (D, R, I, or Other)");
    String party = scanner.nextLine();
    if (party.equals("D")){
        System.out.println("You get a democratic donkey");
    }
    else if (party.equals("R")){
        System.out.println("You get a republican elephant");
    }
    else if (party.equals("I")){
        System.out.println("You get an independent person");
    }
    else{
        System.out.println("You get other");
    }
}


