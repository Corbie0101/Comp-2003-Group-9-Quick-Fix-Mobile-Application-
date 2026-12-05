public class CustomerProfile {

    String customerEmail;
    String customerPassword;

    int failedAttempts = 0;
    boolean locked = false;

    public CustomerProfile(String customerEmail,
                           String customerPassword) {

        this.customerEmail = customerEmail;
        this.customerPassword = customerPassword;
    }

    public boolean customerLogin(String enteredEmail,
                                 String enteredPassword) {

        if (locked) {
            return false;
        }

        if (enteredEmail.equals(customerEmail)
                && enteredPassword.equals(customerPassword)) {

            failedAttempts = 0;
            return true;
        }

        failedAttempts++;

        if (failedAttempts >= 5) {
            locked = true;
        }

        return false;
    }
}