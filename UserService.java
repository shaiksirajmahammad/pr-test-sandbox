import java.util.Map;

class UserService {
    private final Map<Integer, String> emails =
            Map.of(1, "student@example.com");

    String findEmail(int userId) {
        return emails.get(userId);
    }
    String getEmailDomain(int userId) {
        String email = findEmail(userId);
        return email.substring(email.indexOf('@') + 1);
    }
}
