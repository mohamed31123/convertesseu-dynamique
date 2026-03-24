import javax.swing.*;
import java.awt.*;

public class ConvertisseurDynamique extends JFrame {

    private JComboBox<String> comboFrom, comboTo;
    private JTextField inputField;
    private JLabel resultLabel;
    private String currentCategory = "Température";

    public ConvertisseurDynamique() {
        setTitle("Convertisseur Dynamique");
        setSize(450, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        // ===== MENU =====
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Catégorie");

        JMenuItem temp = new JMenuItem("Température");
        JMenuItem poids = new JMenuItem("Poids");
        JMenuItem distance = new JMenuItem("Distance");

        menu.add(temp);
        menu.add(poids);
        menu.add(distance);
        menuBar.add(menu);
        setJMenuBar(menuBar);

        // ===== CENTER PANEL =====
        JPanel centerPanel = new JPanel(new GridLayout(3, 1, 10, 10));

        // ===== INPUT =====
        JPanel inputPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        inputPanel.add(new JLabel("Valeur :"));
        inputField = new JTextField();
        inputPanel.add(inputField);

        // ===== CONVERSION =====
        JPanel conversionPanel = new JPanel(new FlowLayout());

        comboFrom = new JComboBox<>();
        comboTo = new JComboBox<>();
        JButton invertBtn = new JButton("⇄");

        conversionPanel.add(comboFrom);
        conversionPanel.add(invertBtn);
        conversionPanel.add(comboTo);

        // ===== BUTTON =====
        JPanel buttonPanel = new JPanel();
        JButton convertBtn = new JButton("Convertir");
        buttonPanel.add(convertBtn);

        centerPanel.add(inputPanel);
        centerPanel.add(conversionPanel);
        centerPanel.add(buttonPanel);

        add(centerPanel, BorderLayout.CENTER);

        // ===== RESULT =====
        resultLabel = new JLabel("Résultat : ", SwingConstants.CENTER);
        add(resultLabel, BorderLayout.SOUTH);

        // ===== INIT =====
        mettreAJourUnites();

        // ===== EVENTS =====
        temp.addActionListener(e -> {
            currentCategory = "Température";
            mettreAJourUnites();
        });

        poids.addActionListener(e -> {
            currentCategory = "Poids";
            mettreAJourUnites();
        });

        distance.addActionListener(e -> {
            currentCategory = "Distance";
            mettreAJourUnites();
        });

        invertBtn.addActionListener(e -> {
            int i = comboFrom.getSelectedIndex();
            comboFrom.setSelectedIndex(comboTo.getSelectedIndex());
            comboTo.setSelectedIndex(i);
        });

        convertBtn.addActionListener(e -> convertir());
    }

    // ===== UPDATE COMBOBOX =====
    private void mettreAJourUnites() {
        DefaultComboBoxModel<String> model;

        switch (currentCategory) {
            case "Température":
                model = new DefaultComboBoxModel<>(new String[]{"Celsius", "Fahrenheit", "Kelvin"});
                break;
            case "Poids":
                model = new DefaultComboBoxModel<>(new String[]{"Gramme", "Kilogramme", "Livre"});
                break;
            default:
                model = new DefaultComboBoxModel<>(new String[]{"Mètre", "Kilomètre", "Mile"});
        }

        comboFrom.setModel(model);
        comboTo.setModel(new DefaultComboBoxModel<>(modelToArray(model)));
    }

    private String[] modelToArray(DefaultComboBoxModel<String> model) {
        String[] arr = new String[model.getSize()];
        for (int i = 0; i < model.getSize(); i++) {
            arr[i] = model.getElementAt(i);
        }
        return arr;
    }

    // ===== CONVERT =====
    private void convertir() {
        try {
            double value = Double.parseDouble(inputField.getText());
            String from = (String) comboFrom.getSelectedItem();
            String to = (String) comboTo.getSelectedItem();

            double result = 0;

            switch (currentCategory) {
                case "Température":
                    result = convertirTemperature(value, from, to);
                    break;
                case "Poids":
                    result = convertirPoids(value, from, to);
                    break;
                case "Distance":
                    result = convertirDistance(value, from, to);
                    break;
            }

            resultLabel.setText("Résultat : " + String.format("%.2f", result));

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Entrée invalide !");
        }
    }

    // ===== LOGIC (PIVOT) =====
    private double convertirTemperature(double v, String f, String t) {
        double c;

        if (f.equals("Fahrenheit")) c = (v - 32) * 5 / 9;
        else if (f.equals("Kelvin")) c = v - 273.15;
        else c = v;

        if (t.equals("Fahrenheit")) return (c * 9 / 5) + 32;
        if (t.equals("Kelvin")) return c + 273.15;
        return c;
    }

    private double convertirPoids(double v, String f, String t) {
        double g;

        if (f.equals("Kilogramme")) g = v * 1000;
        else if (f.equals("Livre")) g = v * 453.59;
        else g = v;

        if (t.equals("Kilogramme")) return g / 1000;
        if (t.equals("Livre")) return g / 453.59;
        return g;
    }

    private double convertirDistance(double v, String f, String t) {
        double m;

        if (f.equals("Kilomètre")) m = v * 1000;
        else if (f.equals("Mile")) m = v * 1609.34;
        else m = v;

        if (t.equals("Kilomètre")) return m / 1000;
        if (t.equals("Mile")) return m / 1609.34;
        return m;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ConvertisseurDynamique().setVisible(true));
    }
}