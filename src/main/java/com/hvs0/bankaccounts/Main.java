package com.hvs0.bankaccounts;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.math.BigDecimal;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

/**
 * Swing window for {@link BankAccount}: deposit, withdraw, see the balance and history.
 */
public class Main extends JFrame {

    private final BankAccount account = new BankAccount("100-200-300", "Demo Holder");
    private final JLabel balanceLabel = new JLabel();
    private final JTextField amountField = new JTextField(12);
    private final DefaultTableModel historyModel =
            new DefaultTableModel(new Object[] {"Type", "Amount", "Balance after"}, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

    public Main() {
        super("Bank Accounts - Demo Holder");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel top = new JPanel(new BorderLayout(10, 10));
        top.add(new JLabel("Account " + account.getAccountNumber()), BorderLayout.NORTH);
        top.add(balanceLabel, BorderLayout.CENTER);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controls.add(new JLabel("Amount:"));
        controls.add(amountField);
        JButton deposit = new JButton("Deposit");
        deposit.addActionListener(e -> apply(true));
        JButton withdraw = new JButton("Withdraw");
        withdraw.addActionListener(e -> apply(false));
        controls.add(deposit);
        controls.add(withdraw);

        JPanel north = new JPanel(new GridLayout(2, 1, 6, 6));
        north.add(top);
        north.add(controls);

        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        root.add(north, BorderLayout.NORTH);
        root.add(new JScrollPane(new JTable(historyModel)), BorderLayout.CENTER);
        setContentPane(root);
        setSize(480, 360);
        setLocationRelativeTo(null);
        refresh();
    }

    private void apply(boolean deposit) {
        try {
            BigDecimal amount = new BigDecimal(amountField.getText().trim());
            if (deposit) {
                account.deposit(amount);
            } else {
                account.withdraw(amount);
            }
            amountField.setText("");
            refresh();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a number.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void refresh() {
        balanceLabel.setText("Balance: " + account.getBalance());
        historyModel.setRowCount(0);
        for (BankAccount.Transaction t : account.getHistory()) {
            historyModel.addRow(new Object[] {t.type(), t.amount(), t.balanceAfter()});
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
