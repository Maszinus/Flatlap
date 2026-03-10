import com.formdev.flatlaf.FlatLightLaf;
import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.Properties;

public class main extends JFrame {

    private static final String CONFIG_FILE = "config.properties";
    private static final String THEME_KEY = "theme";
    public main() {
        setTitle("Flatlaf");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        createMenu();
        createUI(); 
    }
    private void createMenu() {
        JMenuBar menuBar = new JMenuBar();
        JMenu viewMenu = new JMenu("Widok");
        JMenuItem lightMode = new JMenuItem("Jasny motyw");
        JMenuItem darkMode = new JMenuItem("Ciemny motyw");
        lightMode.addActionListener(e -> switchTheme("light"));
        darkMode.addActionListener(e -> switchTheme("dark"));
        viewMenu.add(lightMode);
        viewMenu.add(darkMode);
        menuBar.add(viewMenu);
        setJMenuBar(menuBar);
    }
    private void createUI() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(20, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 10, 12, 10));
        JPanel topPanel = new JPanel();
        JTextField textField = new JTextField(15);
        JButton button = new JButton("Wyślij");
        JCheckBox checkBox = new JCheckBox("Żyję");
        topPanel.add(textField);
        topPanel.add(button);
        topPanel.add(checkBox);
        String[] columns = {"Nr", "Imię & Nazwisko", "Status"};
        Object[][] data = {
                {"1", "Donald Tusk", "Żyje"},
                {"2", "Jarosław Kaczyński", "Żyje"},
                {"3", "Albert Einstein", "Martwy"}
        };
        JTable table = new JTable(new DefaultTableModel(data, columns));
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        add(panel);
    }
    private void switchTheme(String theme) {
        try {
            if (theme.equals("dark")) {
                UIManager.setLookAndFeel(new FlatDarkLaf());
            } else {
                UIManager.setLookAndFeel(new FlatLightLaf());
            }
            SwingUtilities.updateComponentTreeUI(this);
            saveTheme(theme);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    private void saveTheme(String theme) {
        Properties properties = new Properties();
        properties.setProperty(THEME_KEY, theme);
        try (FileOutputStream fos = new FileOutputStream(CONFIG_FILE)) {
            properties.store(fos, "Application Theme Configuration");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    private static String loadTheme() {
        Properties properties = new Properties();
        try (FileInputStream fis = new FileInputStream(CONFIG_FILE)) {
            properties.load(fis);
            return properties.getProperty(THEME_KEY, "light");
        } catch (IOException e) {
            return "light";
        }
    }
    public static void main(String[] args) {
        try {
            String savedTheme = loadTheme();
            if (savedTheme.equals("dark")) {
                UIManager.setLookAndFeel(new FlatDarkLaf());
            } else {
                UIManager.setLookAndFeel(new FlatLightLaf());
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        SwingUtilities.invokeLater(() -> {
            main frame = new main();
            frame.setVisible(true);
        });
    }
}