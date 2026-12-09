package Methods.SalesDepartment;

public class Invoice {
    // protected access modifier example
    protected void getInvoice() {
        System.out.println("Invoice");
    }

    public void overRidingEx() {
        System.out.println("Inside invoice");
    }

    public int varArgsEx(int a, int ...varArgs) {
        for (int x : varArgs) {
            a = a + x;
        }

        return a;
    }
}
