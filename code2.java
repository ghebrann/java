import java.util.UUID;

class User extends Display {
    protected String username;
    protected String password;
    protected String token;

    void register(String username, String password) {
        this.username = username;
        this.password = password;
        tokenCreation();
        System.out.println("Username: " + this.username);
        System.out.println("Password: " + this.password);
    }

    void tokenCreation() {
        this.token = UUID.randomUUID().toString();
    }

    void showToken() {
        System.out.println("Token generated: " + this.token);
    }

    @Override
    void notification() {
        System.out.println("User created by user");
        showToken();
    }
}