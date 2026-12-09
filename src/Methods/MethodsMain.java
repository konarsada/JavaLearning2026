package Methods;

import Methods.HumanResourse.JobPortal;
import Methods.SalesDepartment.Invoice;
import Methods.SalesDepartment.Order;

public class MethodsMain {
    public static void main(String[] args) {
        Order order = new Order();
        order.getOrder();

        JobPortal jp = new JobPortal();
        jp.getJobPortalInvoice();

        order.overLoadingEx(10);
        order.overLoadingEx(Integer.valueOf(10));
        Integer i = 20;
        order.overLoadingEx(i);

        // overRiding example
        Invoice inv  = new JobPortal();
        inv.overRidingEx();

        Invoice inv2 = new Invoice();
        inv2.overRidingEx();

        JobPortal jp2 = new JobPortal();
        jp2.overRidingEx();

        JobPortal.staticEx();
        jp2.testMethod();

        System.out.println("varArgsEx: " + inv2.varArgsEx(2, 3, 4, 5, 6));
    }
}
