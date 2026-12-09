package Methods.HumanResourse;

import Methods.SalesDepartment.Invoice;

public class JobPortal extends Invoice {
    public void getJobPortalInvoice() {
        System.out.println("Job Portal Invoice");

        // protected access modifier example
        getInvoice();
    }

    @Override
    public void overRidingEx() {
        System.out.println("Inside JobPortal");
    }

    int salary = 10000;
    static int bonus = 5000;
    public static void staticEx() {
        System.out.println("Inside JobPortal static method");
        // Static methods can not access Non-Static Instance variables and methods
        bonus = 2000;
        // salary = 2000; // This will cause a compilation error

        System.out.println("in staticEx before update, bonus: " + bonus);
        bonus = 3000;
        System.out.println("in staticEx after update, bonus: " + bonus);
    }

    public void testMethod() {
        System.out.println("in testMethod before update, bonus: " + bonus);
        bonus = 4000;
        System.out.println("in testMethod after update, bonus: " + bonus);
    }
}
