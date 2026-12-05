public class StaffProfile {

    String StaffEmail;
    String StaffPassword;
    String role = "Staff";

    int FailedAttempts = 0;
    boolean Locked = false;

    public StaffProfile(String StaffEmail, String StaffPassword) {

        this.StaffEmail = StaffEmail;
        this.StaffPassword = StaffPassword;
    }

    public boolean StaffLogin(String EnteredEmail,
                              String EnteredPassword) {

        if (Locked) {
            return false;
        }

        if (EnteredEmail.equals(StaffEmail)
                && EnteredPassword.equals(StaffPassword)) {

            FailedAttempts = 0;
            return true;
        }

        FailedAttempts++;

        if (FailedAttempts >= 3) {
            Locked = true;
        }
        return false;
    }
}