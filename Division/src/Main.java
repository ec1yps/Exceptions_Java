void main() {
    for (int i = 0; i < 3; i++){
        System.out.print("Введите число: ");
        Scanner in = new Scanner(System.in);
        int a = 1;
        try{
            a = in.nextInt();
        }catch (InputMismatchException ex) {
            System.out.println("Введено не число");
        }

        try{
            System.out.println(100 / a);
        }catch (ArithmeticException ex){
            System.out.println(ex.getMessage());
        }
    }
}
