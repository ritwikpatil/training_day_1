public class sec1_6 {
    public static void main(String[] args) {
        int marks = 100;
        if (marks >= 90){
            System.out.println("A");
        }else if(marks >= 75 && marks <= 89){
            System.out.println("B");
        }else if (marks >= 79 && marks <= 50){
            System.out.println("C");
        }else {
            System.out.println("Fail");
        }
    }
}
