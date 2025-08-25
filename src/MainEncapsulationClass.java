public class MainEncapsulationClass {
    public static void main(String[] args) {
        Teacher teacher1 =new Teacher();
        teacher1.setId(222);
        teacher1.setName("Deepika");
        teacher1.setEmail("deepika123@gmail.com");
        teacher1.setSalary(30000.00);
        teacher1.setQualification("MSc");

        System.out.println("Teacher1 is :" +teacher1);
        System.out.println("Teacher1 email is :" +teacher1.getEmail());
        System.out.println("Teacher1 qualification is : " +teacher1.getQualification());
    }
}
