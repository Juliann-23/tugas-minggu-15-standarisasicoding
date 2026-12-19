public class UserServiceRefactored {
    private static final int MINIMUM_ADULT_AGE = 18;
    private static final String TYPE_ADMIN = "admin";
    private static final String TYPE_USER = "user";
    private static final String ROLE_SUPER = "super";

    public record UserRequest(
        String type,
        String name,
        int age,
        String email,
        boolean isActive,
        String role,
        int dept
    ) {}

    public String processUser(UserRequest request) {
        if (request == null || request.type() == null) {
            return "Unknown";
        }
        if (TYPE_ADMIN.equals(request.type())) {
            return processAdmin(request);
        }
        if (TYPE_USER.equals(request.type())) {
            return processRegularUser(request);
        }
        return "Unknown";
    }

    private String processAdmin(UserRequest request) {
        if (request.age() <= MINIMUM_ADULT_AGE) {
            return "Too young";
        }
        if (!request.isActive()) {
            return "Inactive Admin";
        }
        if (ROLE_SUPER.equals(request.role())) {
            return "Admin Super: " + request.name();
        }
        return "Admin: " + request.name();
    }

    private String processRegularUser(UserRequest request) {
        if (request.age() <= MINIMUM_ADULT_AGE) {
            return "Young User";
        }
        return "User: " + request.name();
    }
}
