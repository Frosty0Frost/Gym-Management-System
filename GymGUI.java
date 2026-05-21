import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

public class GymGUI extends JFrame implements ActionListener 
{
    private ArrayList<GymMember> members = new ArrayList<>();

    private JTextField idField, nameField, locationField, phoneField, emailField,
            referralField, paidAmountField, removalReasonField, trainerNameField,
            regularPlanPriceField, premiumPlanChargeField, discountAmountField;

    private JRadioButton maleRadio, femaleRadio;
    private ButtonGroup genderGroup;

    private JComboBox<String> planCombo;

    private JRadioButton regularRadio, premiumRadio;
    private ButtonGroup memberTypeGroup;

    private JComboBox<String> dobDayBox, dobMonthBox, dobYearBox;
    private JComboBox<String> msDayBox, msMonthBox, msYearBox;

    private JButton addMemberButton;

    public GymGUI() 
    {
        
        setTitle("Gym Membership System");
        setSize(1000, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(0, 2));

        add(new JLabel("Member Type:"));
        JPanel typePanel = new JPanel();
        regularRadio = new JRadioButton("Regular Member");
        premiumRadio = new JRadioButton("Premium Member");
        memberTypeGroup = new ButtonGroup();
        memberTypeGroup.add(regularRadio);
        memberTypeGroup.add(premiumRadio);
        regularRadio.setSelected(true);
        typePanel.add(regularRadio);
        typePanel.add(premiumRadio);
        add(typePanel);

        regularRadio.addActionListener(e -> toggleFields());
        premiumRadio.addActionListener(e -> toggleFields());

        idField = addField("ID:");
        nameField = addField("Name:");
        locationField = addField("Location:");
        phoneField = addField("Phone:");
        emailField = addField("Email:");

        add(new JLabel("Gender:"));
        JPanel genderPanel = new JPanel();
        maleRadio = new JRadioButton("Male");
        femaleRadio = new JRadioButton("Female");
        genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);
        genderPanel.add(maleRadio);
        genderPanel.add(femaleRadio);
        add(genderPanel);

        dobDayBox = addDateBox("DOB (dd/mm/yyyy):", 1950, 2025);
        msDayBox = addDateBox("Membership Start Date (dd/mm/yyyy):", 2000, 2030);

        referralField = addField("Referral Source:");
        paidAmountField = addField("Paid Amount:");
        removalReasonField = addField("Removal Reason:");
        trainerNameField = addField("Trainer Name:");

        regularPlanPriceField = new JTextField();
        regularPlanPriceField.setEditable(false);
        add(new JLabel("Regular Plan Price:"));
        add(regularPlanPriceField);

        premiumPlanChargeField = new JTextField("50000");
        premiumPlanChargeField.setEditable(false);
        add(new JLabel("Premium Plan Charge:"));
        add(premiumPlanChargeField);

        discountAmountField = new JTextField();
        discountAmountField.setEditable(false);
        add(new JLabel("Discount Amount:"));
        add(discountAmountField);

        add(new JLabel("Plan (Regular Only):"));
        planCombo = new JComboBox<>(new String[]{"Basic", "Standard", "Deluxe"});
        add(planCombo);

        // Plan price auto update
        planCombo.addActionListener(e -> 
        {
            String plan = (String) planCombo.getSelectedItem();
            double price = switch (plan.toLowerCase()) 
            {
                case "basic" -> 6500;
                case "standard" -> 12500;
                case "deluxe" -> 18500;
                default -> 0;
            };
            regularPlanPriceField.setText(String.valueOf(price));
        });
        planCombo.setSelectedItem("Basic"); // trigger initial price

        addMemberButton = new JButton("Add Member");
        addMemberButton.addActionListener(this);
        add(addMemberButton);

        String[] buttons = {
            "Activate Membership", "Deactivate Membership",
            "Mark Attendance", "Upgrade Plan", "Calculate Discount",
            "Revert Regular Member", "Revert Premium Member",
            "Pay Due Amount", "Display", "Clear"
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.addActionListener(this);
            add(btn);
        }

        // ✅ Move these to the bottom
        JButton saveBtn = new JButton("Save to File");
        saveBtn.addActionListener(this);
        add(saveBtn);

        JButton readBtn = new JButton("Read from File");
        readBtn.addActionListener(this);
        add(readBtn);

        toggleFields();
        setVisible(true);
    }

    private JTextField addField(String label) {
        add(new JLabel(label));
        JTextField field = new JTextField();
        add(field);
        return field;
    }

    private JComboBox<String> addDateBox(String label, int startYear, int endYear) 
    {
        add(new JLabel(label));
        JPanel panel = new JPanel();
        JComboBox<String> dayBox = new JComboBox<>(generateNumbers(1, 31));
        JComboBox<String> monthBox = new JComboBox<>(generateNumbers(1, 12));
        JComboBox<String> yearBox = new JComboBox<>(generateNumbers(startYear, endYear));
        panel.add(dayBox); panel.add(new JLabel("/")); panel.add(monthBox);
        panel.add(new JLabel("/")); panel.add(yearBox);
        add(panel);
        if (label.contains("DOB")) {
            dobMonthBox = monthBox; dobYearBox = yearBox;
            return dobDayBox = dayBox;
        } else {
            msMonthBox = monthBox; msYearBox = yearBox;
            return msDayBox = dayBox;
        }
    }

    private String[] generateNumbers(int start, int end) {
        String[] result = new String[end - start + 1];
        for (int i = 0; i < result.length; i++) {
            result[i] = String.format("%02d", i + start);
        }
        return result;
    }

    private void toggleFields() {
        boolean isRegular = regularRadio.isSelected();
        referralField.setEnabled(isRegular);
        planCombo.setEnabled(isRegular);
        trainerNameField.setEnabled(!isRegular);
        paidAmountField.setEnabled(!isRegular);
        discountAmountField.setEnabled(!isRegular);
    }

    private String getDate(JComboBox<String> day, JComboBox<String> month, JComboBox<String> year) {
        return day.getSelectedItem() + "/" + month.getSelectedItem() + "/" + year.getSelectedItem();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        int id = -1;

        try {
            id = Integer.parseInt(idField.getText().trim());
        } catch (NumberFormatException ex) {
            if (!command.equals("Clear")) {
                JOptionPane.showMessageDialog(this, "Invalid or missing ID.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        String name = nameField.getText().trim();
        String location = locationField.getText().trim();
        String phone = phoneField.getText().trim();

        if (!command.equals("Clear")) {
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Name is required.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (location.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Location is required.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!phone.matches("\\d+")) {
                JOptionPane.showMessageDialog(this, "Phone must be numeric.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        GymMember found = null;
        for (GymMember m : members) {
            if (m.getId() == id) {
                found = m;
                break;
            }
        }

        switch (command) {
            case "Add Member" -> {
                if (found != null) {
                    JOptionPane.showMessageDialog(this, "Member ID already exists.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String email = emailField.getText();
                String gender = maleRadio.isSelected() ? "Male" : "Female";
                String dob = getDate(dobDayBox, dobMonthBox, dobYearBox);
                String ms = getDate(msDayBox, msMonthBox, msYearBox);

                if (regularRadio.isSelected()) {
                    String referral = referralField.getText();
                    members.add(new RegularMember(id, name, location, phone, email, gender, dob, ms, referral));
                    JOptionPane.showMessageDialog(this, "Regular Member added.");
                } else {
                    String trainer = trainerNameField.getText();
                    members.add(new PremiumMember(id, name, location, phone, email, gender, dob, ms, trainer));
                    JOptionPane.showMessageDialog(this, "Premium Member added.");
                }
            }

            case "Activate Membership" -> {
                if (found != null) {
                    found.activateMembership();
                    JOptionPane.showMessageDialog(this, "Membership activated.");
                }
            }

            case "Deactivate Membership" -> {
                if (found != null) {
                    found.deactivateMembership();
                    JOptionPane.showMessageDialog(this, "Membership deactivated.");
                }
            }

            case "Mark Attendance" -> {
                if (found != null && found.getActiveStatus()) {
                    found.markAttendance();
                    JOptionPane.showMessageDialog(this, "Attendance marked.");
                }
            }

            case "Upgrade Plan" -> {
                if (found instanceof RegularMember rm && rm.getActiveStatus()) {
                    String newPlan = (String) planCombo.getSelectedItem();
                    String result = rm.upgradePlan(newPlan);
                    JOptionPane.showMessageDialog(this, result);
                }
            }

            case "Calculate Discount" -> {
                if (found instanceof PremiumMember pm) {
                    String result = pm.calculateDiscount();
                    discountAmountField.setText(String.valueOf(pm.getDiscountAmount()));
                    JOptionPane.showMessageDialog(this, result);
                }
            }

            case "Revert Regular Member" -> {
                if (found instanceof RegularMember rm) {
                    rm.revertRegularMember(removalReasonField.getText());
                    JOptionPane.showMessageDialog(this, "Regular member reverted.");
                }
            }

            case "Revert Premium Member" -> {
                if (found instanceof PremiumMember pm) {
                    pm.revertPremiumMember();
                    JOptionPane.showMessageDialog(this, "Premium member reverted.");
                }
            }

            case "Pay Due Amount" -> {
                if (found instanceof PremiumMember pm) {
                    try {
                        double amt = Double.parseDouble(paidAmountField.getText());
                        String result = pm.payDueAmount(amt);
                        JOptionPane.showMessageDialog(this, result);
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(this, "Invalid paid amount.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }

            case "Display" -> {
                StringBuilder sb = new StringBuilder();
                for (GymMember gm : members) {
                    ByteArrayOutputStream baos = new ByteArrayOutputStream();
                    PrintStream ps = new PrintStream(baos);
                    PrintStream old = System.out;
                    System.setOut(ps);
                    gm.display();
                    System.out.flush();
                    System.setOut(old);
                    sb.append(baos.toString()).append("\n-----------------------------\n");
                }
                JTextArea area = new JTextArea(sb.toString());
                area.setEditable(false);
                JOptionPane.showMessageDialog(this, new JScrollPane(area), "All Members", JOptionPane.INFORMATION_MESSAGE);
            }

            case "Clear" -> {
                for (Component c : getContentPane().getComponents()) {
                    if (c instanceof JTextField tf && tf.isEditable()) {
                        tf.setText("");
                    }
                }
                genderGroup.clearSelection();
            }

            case "Save to File" -> {
                try (PrintWriter writer = new PrintWriter("MemberDetails.txt")) {
                    for (GymMember m : members) {
                        ByteArrayOutputStream baos = new ByteArrayOutputStream();
                        PrintStream ps = new PrintStream(baos);
                        PrintStream oldOut = System.out;
                        System.setOut(ps);
                        m.display();
                        System.out.flush();
                        System.setOut(oldOut);
                        writer.println(baos.toString());
                        writer.println("----------------------------------");
                    }
                    JOptionPane.showMessageDialog(this, "Saved to MemberDetails.txt");
                } catch (Exception ex) 
                {
                    JOptionPane.showMessageDialog(this, "Error saving to file.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }

            case "Read from File" -> {
                try (BufferedReader reader = new BufferedReader(new FileReader("MemberDetails.txt"))) {
                    StringBuilder content = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        content.append(line).append("\n");
                    }
                    JTextArea area = new JTextArea(content.toString());
                    area.setEditable(false);
                    JOptionPane.showMessageDialog(this, new JScrollPane(area), "File Content", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error reading from file.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    public static void main(String[] args) {
        new GymGUI();
    }
}
