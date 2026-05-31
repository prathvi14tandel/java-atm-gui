import java.awt.*;
import javax.swing.*;

public class ATM_GUI extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private JTextField pinField;
    private JLabel balanceLabel;
    private double balance = 5000.00;
    private final String PIN = "1234";   // Default PIN

    public ATM_GUI() {
        setTitle("🏧 Java ATM Machine");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Add screens
        mainPanel.add(loginPanel(), "login");
        mainPanel.add(menuPanel(), "menu");
        mainPanel.add(depositPanel(), "deposit");
        mainPanel.add(withdrawPanel(), "withdraw");

        add(mainPanel);
        cardLayout.show(mainPanel, "login");
    }

    // 🔐 Login Panel
    private JPanel loginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);

        JLabel title = new JLabel("🏧 Welcome to Java ATM");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(title, gbc);

        JLabel pinLabel = new JLabel("Enter PIN: ");
        pinField = new JTextField(10);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(pinLabel, gbc);
        gbc.gridx = 1;
        panel.add(pinField, gbc);

        JButton loginBtn = new JButton("Login");
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        panel.add(loginBtn, gbc);

        loginBtn.addActionListener(e -> {
            String enteredPin = pinField.getText();
            if (enteredPin.equals(PIN)) {
                pinField.setText("");
                cardLayout.show(mainPanel, "menu");
            } else {
                JOptionPane.showMessageDialog(this, "❌ Incorrect PIN", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        return panel;
    }

    // 🏠 Main Menu Panel
    private JPanel menuPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JButton checkBalanceBtn = new JButton("Check Balance");
        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");
        JButton logoutBtn = new JButton("Logout");

        panel.add(new JLabel("🏧 ATM Main Menu", SwingConstants.CENTER));
        panel.add(checkBalanceBtn);
        panel.add(depositBtn);
        panel.add(withdrawBtn);
        panel.add(logoutBtn);

        checkBalanceBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "💰 Current Balance: ₹" + balance);
        });

        depositBtn.addActionListener(e -> cardLayout.show(mainPanel, "deposit"));
        withdrawBtn.addActionListener(e -> cardLayout.show(mainPanel, "withdraw"));
        logoutBtn.addActionListener(e -> cardLayout.show(mainPanel, "login"));

        return panel;
    }

    // ➕ Deposit Panel
    private JPanel depositPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);

        JLabel label = new JLabel("Enter Deposit Amount:");
        JTextField amountField = new JTextField(10);
        JButton depositBtn = new JButton("Deposit");
        JButton backBtn = new JButton("Back");

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(label, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        panel.add(amountField, gbc);

        gbc.gridy = 2; gbc.gridx = 0;
        panel.add(depositBtn, gbc);
        gbc.gridx = 1;
        panel.add(backBtn, gbc);

        depositBtn.addActionListener(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText());
                if (amount <= 0) {
                    JOptionPane.showMessageDialog(this, "⚠️ Enter a valid amount");
                } else {
                    balance += amount;
                    JOptionPane.showMessageDialog(this, "✅ ₹" + amount + " deposited successfully.");
                    amountField.setText("");
                    cardLayout.show(mainPanel, "menu");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "⚠️ Invalid input");
            }
        });

        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "menu"));
        return panel;
    }

    // ➖ Withdraw Panel
    private JPanel withdrawPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);

        JLabel label = new JLabel("Enter Withdraw Amount:");
        JTextField amountField = new JTextField(10);
        JButton withdrawBtn = new JButton("Withdraw");
        JButton backBtn = new JButton("Back");

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(label, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        panel.add(amountField, gbc);

        gbc.gridy = 2; gbc.gridx = 0;
        panel.add(withdrawBtn, gbc);
        gbc.gridx = 1;
        panel.add(backBtn, gbc);

        withdrawBtn.addActionListener(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText());
                if (amount <= 0) {
                    JOptionPane.showMessageDialog(this, "⚠️ Enter a valid amount");
                } else if (amount > balance) {
                    JOptionPane.showMessageDialog(this, "❌ Insufficient balance");
                } else {
                    balance -= amount;
                    JOptionPane.showMessageDialog(this, "💸 ₹" + amount + " withdrawn successfully.");
                    amountField.setText("");
                    cardLayout.show(mainPanel, "menu");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "⚠️ Invalid input");
            }
        });

        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "menu"));
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ATM_GUI().setVisible(true);
        });
    }
}
