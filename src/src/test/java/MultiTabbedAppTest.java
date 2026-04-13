import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.swing.*;

import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;
class MultiTabbedAppTest {
    public MultiTabbedApp app;

    @BeforeEach
    void setUp() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            app = new MultiTabbedApp();
        });
    }
    @Test
    void testTabCountAndTitles() {
        JTabbedPane tabbedPane = findComponent(app, JTabbedPane.class);

        assertNotNull(tabbedPane, "TabbedPane should exist");
        assertEquals(5, tabbedPane.getTabCount(), "Should have 5 tabs");

        assertEquals("Profile", tabbedPane.getTitleAt(0));
        assertEquals("Settings", tabbedPane.getTitleAt(1));
        assertEquals("Inventory", tabbedPane.getTitleAt(2));
        assertEquals("Scheduler", tabbedPane.getTitleAt(3));
        assertEquals("System Logs", tabbedPane.getTitleAt(4));
    }

    @Test
    void testProfileTabComponents() {
        JTabbedPane tabbedPane = findComponent(app, JTabbedPane.class);
        JPanel profilePanel = (JPanel) tabbedPane.getComponentAt(0);

        // Verify there's a button in the Profile tab
        JButton saveButton = findComponent(profilePanel, JButton.class);
        assertNotNull(saveButton);
        assertEquals("Save Profile", saveButton.getText());
    }

    @Test
    void testInventoryTabHasTable() {
        JTabbedPane tabbedPane = findComponent(app, JTabbedPane.class);
        JPanel inventoryPanel = (JPanel) tabbedPane.getComponentAt(2);

        // Check for JTable (usually inside a JViewport inside a JScrollPane)
        JTable table = findComponent(inventoryPanel, JTable.class);
        assertNotNull(table, "Inventory tab should contain a JTable");
        assertEquals(3, table.getRowCount(), "Table should have 3 initial rows");
    }

    private <T extends Component> T findComponent(Container container, Class<T> type) {
        for (Component c : container.getComponents()) {
            if (type.isInstance(c)) {
                return type.cast(c);
            } else if (c instanceof Container) {
                T result = findComponent((Container) c, type);
                if (result != null) return result;
            }
        }
        return null;
    }
}