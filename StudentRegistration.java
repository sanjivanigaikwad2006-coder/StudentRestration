
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentRegistration extends JFrame implements ActionListener {

    JLabel title, nameLabel, rollLabel, emailLabel;
    JLabel courseLabel, genderLabel, yearLabel;

    JTextField nameField, rollField, emailField;

    JComboBox<String> courseBox, yearBox;

    JRadioButton male, female, other;
    ButtonGroup genderGroup;

    JButton submitButton, resetButton;

    StudentRegistration() {

        setTitle("Student Registration System");
        setSize(450, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main Panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(8, 2, 10, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Title
        title = new JLabel("STUDENT REGISTRATION");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(title);
        panel.add(new JLabel(""));

        // Name
        nameLabel = new JLabel("Student Name:");
        nameField = new JTextField();
        panel.add(nameLabel);
        panel.add(nameField);

        // Roll Number
        rollLabel = new JLabel("Roll Number:");
        rollField = new JTextField();
        panel.add(rollLabel);
        panel.add(rollField);

        // Email
        emailLabel = new JLabel("Email:");
        emailField = new JTextField();
        panel.add(emailLabel);
        panel.add(emailField);

        // Course
        courseLabel = new JLabel("Course:");
        String courses[] = {"Select Course", "BTech IT", "BTech CSE", "BTech AI & DS"};
        courseBox = new JComboBox<>(courses);
        panel.add(courseLabel);
        panel.add(courseBox);

        // Gender
        genderLabel = new JLabel("Gender:");
        JPanel genderPanel = new JPanel();

        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        other = new JRadioButton("Other");

        genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);
        genderGroup.add(other);

        genderPanel.add(male);
        genderPanel.add(female);
        genderPanel.add(other);

        panel.add(genderLabel);
        panel.add(genderPanel);

        // Year
        yearLabel = new JLabel("Academic Year:");
        String years[] = {"Select Year", "First Year", "Second Year",
                          "Third Year", "Fourth Year"};
        yearBox = new JComboBox<>(years);

        panel.add(yearLabel);
        panel.add(yearBox);

        // Buttons
        submitButton = new JButton("SUBMIT");
        resetButton = new JButton("RESET");

        panel.add(submitButton);
        panel.add(resetButton);

        submitButton.addActionListener(this);
        resetButton.addActionListener(this);

        add(panel);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == submitButton) {

            String name = nameField.getText();
            String roll = rollField.getText();
            String email = emailField.getText();

            String course = (String) courseBox.getSelectedItem();
            String year = (String) yearBox.getSelectedItem();

            String gender = "";

            if (male.isSelected())
                gender = "Male";
            else if (female.isSelected())
                gender = "Female";
            else if (other.isSelected())
                gender = "Other";

            if (name.isEmpty() || roll.isEmpty() || email.isEmpty()
                || gender.isEmpty()
                || course.equals("Select Course")
                || year.equals("Select Year")) {

                JOptionPane.showMessageDialog(this,
                    "Please fill all details!");

            } else {

                JOptionPane.showMessageDialog(this,
                    "Registration Successful!\n\n"
                    + "Name: " + name
                    + "\nRoll Number: " + roll
                    + "\nEmail: " + email
                    + "\nCourse: " + course
                    + "\nGender: " + gender
                    + "\nAcademic Year: " + year);
            }
        }

        if (e.getSource() == resetButton) {

            nameField.setText("");
            rollField.setText("");
            emailField.setText("");

            courseBox.setSelectedIndex(0);
            yearBox.setSelectedIndex(0);

            genderGroup.clearSelection();
        }
    }

    public static void main(String[] args) {
        new StudentRegistration();
    }
}
