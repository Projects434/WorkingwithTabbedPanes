import javax.swing.*;
import java.awt.*;

public class MultiTabbedApp extends JFrame{
    public MultiTabbedApp() {
        setTitle("Multi-Section Management System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Initialize the Tabbed Pane
        JTabbedPane tabbedPane = new JTabbedPane();

        // 1. Profile Tab (Input Fields)
        tabbedPane.addTab("Profile", createProfileTab());

        // 2. Settings Tab (Checkboxes & Radio Buttons)
        tabbedPane.addTab("Settings", createSettingsTab());

        // 3. Inventory Tab (Table)
        tabbedPane.addTab("Inventory", createInventoryTab());

        // 4. Scheduler Tab (Date/Spinner Elements)
        tabbedPane.addTab("Scheduler", createSchedulerTab());

        // 5. Logs Tab (Text Area & ScrollPane)
        tabbedPane.addTab("System Logs", createLogsTab());

        add(tabbedPane);
    }

    private JPanel createProfileTab() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.add(new JLabel("First Name:"));
        panel.add(new JTextField());
        panel.add(new JLabel("Email:"));
        panel.add(new JTextField());
        panel.add(new JButton("Save Profile"));
        return panel;
    }

    private JPanel createSettingsTab() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder("Preferences"));
        panel.add(new JCheckBox("Enable Notifications"));
        panel.add(new JCheckBox("Dark Mode"));

        ButtonGroup group = new ButtonGroup();
        JRadioButton rb1 = new JRadioButton("Automatic Updates", true);
        JRadioButton rb2 = new JRadioButton("Manual Updates");
        group.add(rb1);
        group.add(rb2);
        panel.add(rb1);
        panel.add(rb2);
        return panel;
    }

    private JPanel createInventoryTab() {
        JPanel panel = new JPanel(new BorderLayout());
        String[] columns = {"ID", "Item Name", "Stock"};
        Object[][] data = {{1, "Keyboard", 15}, {2, "Mouse", 30}, {3, "Monitor", 5}};
        JTable table = new JTable(data, columns);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createSchedulerTab() {
        JPanel panel = new JPanel(new FlowLayout());
        panel.add(new JLabel("Select Priority (1-10):"));
        panel.add(new JSpinner(new SpinnerNumberModel(5, 1, 10, 1)));
        panel.add(new JLabel("Category:"));
        panel.add(new JComboBox<>(new String[]{"Work", "Personal", "Urgent"}));
        return panel;
    }

    private JPanel createLogsTab() {
        JPanel panel = new JPanel(new BorderLayout());
        JTextArea textArea = new JTextArea("System started...\nLoading modules...\nReady.");
        textArea.setEditable(false);
        panel.add(new JScrollPane(textArea), BorderLayout.CENTER);
        return panel;
    }
}
