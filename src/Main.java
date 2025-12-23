public class Main {
    public static void main(String[] args) {

        Donor donor1 = new Donor("Ali", "ali@mail.com");
        Donor donor2 = new Donor("Ayan", "ayan@mail.com");

        Charity charity1 = new Charity("Save Children", "Education");
        Charity charity2 = new Charity("Green Earth", "Environment");

        Donation donation1 = new Donation(donor1, charity1, 100.0);
        Donation donation2 = new Donation(donor2, charity2, 150.0);

        System.out.println(donor1);
        System.out.println(donor2);
        System.out.println(charity1);
        System.out.println(charity2);
        System.out.println(donation1);
        System.out.println(donation2);

        if (donation1.getAmount() > donation2.getAmount()) {
            System.out.println("Donation 1 is larger");
        } else {
            System.out.println("Donation 2 is larger");
        }
    }
}