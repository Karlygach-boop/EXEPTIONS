//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner scan = new Scanner(System.in);
    System.out.println("enter number (square root num):");
    double number = scan.nextDouble();
    int sqrt = (int) Math.sqrt(number);
    if (sqrt*sqrt != number) {
        throw new RuntimeException("It's not a square root!");
    }
    System.out.println(sqrt);




//    double a = Math.sqrt(15);
//    System.out.println((int)a);
}
