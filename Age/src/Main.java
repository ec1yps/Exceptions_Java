void main() {
    try{
        System.out.println(parseAge("54"));
        System.out.println(parseAge("167"));
    }catch (Exception ex){
        System.out.println(ex.getMessage());
    }
    System.out.println(parseAge("asd"));

}

static int parseAge(String input){
    try {
        int age = Integer.parseInt(input);
       if (age < 0 || age > 150)
           throw new IllegalArgumentException("Возраст должен быть от 0 до 150");
       return age;
    }catch (NumberFormatException ex){
        System.out.println("Ошибка: " + ex.getMessage());
    }
    return 0;
}
