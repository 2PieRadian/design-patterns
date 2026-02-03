public class User {
    private String name;
    private String email;

    public User(Builder builder) {
        this.name = builder.name;
        this.email = builder.email;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String name;
        private String email;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public User build() {
            if (name == null || email == null) {
                throw new IllegalStateException("name and email are required!");
            }

            return new User(this);
        }
    }

    public String getName() {
        return this.name;
    }

    public String getEmail() {
        return this.email;
    }
}
