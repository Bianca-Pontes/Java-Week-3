import javax.swing.JOptionPane;

public class GUIInputConverter {
    public static void main(String[] args) {

        //Ask the student for their age as a string and then convert to a integer

        String ageInput =JOptionPane.showInputDialog("Enter your age: ");
        int age = Integer.parseInt(ageInput);

        //Ask the student for the total hours that they studied

        String hoursInput = JOptionPane.showInputDialog("Enter the hours you studied last week: ");
        double hoursStudied = Double.parseDouble(hoursInput);

        //Ask the student if they are a morning person by using boolean value

        String morningInput = JOptionPane.showInputDialog("Are you a morning person? (true/false): ");
        boolean isMorningPerson = Boolean.parseBoolean(morningInput);

        //Ask the student their favorite grade letter using char

        String gradeInput = JOptionPane.showInputDialog("What is your favorite grade letter?: ");
        char favoriteGrade = gradeInput.charAt(0);

         //Ask the student how old they will be in 5 years

        int ageNextYear = age + 5;

        // Convert the amount of hours that was studied in minutes

        double studiedMins = hoursStudied * 60;

        // Displaying the message

        String message = "Summary of Results: \n\n"
                + "Current Age: " + age + "\n"
                + "Age in 5 Years: " + ageNextYear + "\n\n"
                + "Studied Time in Hours: " + hoursStudied + "\n"
                + "Studied Time in Minutes: " + studiedMins + "\n\n"
                + "Is a Morning Person?: " + isMorningPerson + "\n"
                + "Favorite Grade Letter: " + favoriteGrade;

        JOptionPane.showMessageDialog(null, message);

    }
}
