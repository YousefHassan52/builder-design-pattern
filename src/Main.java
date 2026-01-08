
void main() {

    User user1=new User.UserBuilder("yousef").setAddress("giza").build();

    user1.print();
    System.out.println();
    User user2=new User.UserBuilder("seif").build();
    user2.print();

}
