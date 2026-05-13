public class DiscountCalculator {

     public int calculateDiscount(String customerType,
                                 int totalOrdersInLastYear,
                                 boolean isSubscribedToNewsletter) {

        int discount = 5;

        // invalid case
        if (customerType.equals("NEW") && totalOrdersInLastYear >= 10) {
            throw new IllegalArgumentException("Invalid customer data");
        }

        // newsletter bonus
        if (isSubscribedToNewsletter) {
            discount += 2;
        }

        // customer type bonus
        if (customerType.equals("REGULAR")) {
            discount += 3;
        } else if (customerType.equals("PREMIUM")) {
            discount += 5;
        }

        // loyalty bonus
        if (totalOrdersInLastYear >= 10) {
            discount += 5;
        }

        // max limit
        if (discount > 15) {
            discount = 15;
        }

        return discount;
    }
}
