class Admin extends User {
    private final String role = "admin";

    @Override
    void notification() {
        System.out.println("User created by " + this.role);
        showToken();
    }
}