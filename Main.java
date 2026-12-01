public class Main {
    public static void main(String[] args) {
    // when we try access them directly we get an error - variable are non-static, 
    // we have to create an object to access them
    // non-static used when getting specific data or thing i.e results
    // static used when getting general - change for one can change for all
    student student1 = new student();

    System.out.println(student1.name);
    System.out.println(student1.ID);
    System.out.println(student1.email);
    student1.getAdmin();
}
}
