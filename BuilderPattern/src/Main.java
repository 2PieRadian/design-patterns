public class Main {
    public static void main(String[] args) {
        User user1 = User.builder()
                .name("Raman")
                .email("raman@gmail.com")
                .build();


        System.out.println(user1.getName());
        System.out.println(user1.getEmail());
    }
}