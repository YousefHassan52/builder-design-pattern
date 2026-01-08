public class User {
    private String name;
    private String address;
    private int age;

    private User(UserBuilder builder) {
        this.name=builder.name;
        this.address=builder.address;
        this.age=builder.age;
    }

    public void print() {
        System.out.println("Name: "+this.name);
        System.out.println("Address: "+this.address);
        System.out.println("Age: "+this.age);

    }

    public static class UserBuilder {
       private String name;
         private String address;
       private int age;

        public UserBuilder (String name) {
            this.name = name;
//        return this; constructor already return to you the object !
        }
        public UserBuilder setAddress(String address) {
            this.address = address;
            return this;
        }
        public UserBuilder setAge(int age) {
            this.age = age;
            return this;
        }
        public User build() {
            return new User(this);
        }

    }

}
