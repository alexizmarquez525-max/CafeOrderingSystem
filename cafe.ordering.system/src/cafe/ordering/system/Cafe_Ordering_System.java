package cafe.ordering.system;

import java.awt.EventQueue;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import javax.swing.JCheckBox;
import javax.swing.JTextField;
import javax.swing.JSeparator;
import javax.swing.ButtonGroup;
import javax.swing.JRadioButton;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;


public class Cafe_Ordering_System extends JFrame {

    private static final long serialVersionUID = 1L;

    // ─── Main content panel ───────────────────────────────────────────────────
    private JPanel contentPaneCfSystem;

    // ─── Coffee quantity fields ───────────────────────────────────────────────
    private JTextField tfEspressoQty;
    private JTextField tfCappuccinoQty;
    private JTextField tfAmericanoQty;
    private JTextField tfCaramelMacchiatoQty;
    private JTextField tfMochaQty;

    // ─── Non-coffee drink quantity fields ─────────────────────────────────────
    private JTextField tfHotChocolateQty;
    private JTextField tfStrawberryMilkQty;
    private JTextField tfMatchaLatteQty;
    private JTextField tfFreshLemonade;

    // ─── Pastry quantity fields ───────────────────────────────────────────────
    private JTextField tfCroissantQty;
    private JTextField tfBlueberryMuffinQty;
    private JTextField tfCinnamonRollQty;
    private JTextField tfBananaBreadQty;
    private JTextField tfChocolateCroissantQty;

    // ─── Dessert quantity fields ──────────────────────────────────────────────
    private JTextField tfCheesecakePrice;
    private JTextField tfChocolateCakeQty;
    private JTextField tfIceCreamQty;
    private JTextField tfBrowniesQty;
    private JTextField tfDonutsQty;

    // ─── Add-on quantity fields ───────────────────────────────────────────────
    private JTextField tfExtraShotQty;
    private JTextField tfExtraSyrupQty;
    private JTextField tfWhippedCreamQty;
    private JTextField tfExtraIceQty;
    private JTextField tfUpgradeSizeQty;

    // ─── Payment fields ───────────────────────────────────────────────────────
    private JTextField txtAa;       // Due Amount display field
    private JTextField textField;   // Cash Amount input field

    // ─── Discount radio button group ──────────────────────────────────────────
    private ButtonGroup discountGroup;

    
    private ImageIcon loadIcon(String path) {
        ImageIcon raw = new ImageIcon(path);
        Image scaled = raw.getImage().getScaledInstance(18, 18, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }

   
    private JLabel makePrice(String amount) {
        JLabel label = new JLabel(amount);
        label.setFont(new Font("Dialog", Font.PLAIN, 9));
        label.setForeground(new Color(211, 211, 211));
        return label;
    }

    
    private void checkbox(JCheckBox check, JTextField field) {
        field.setEnabled(false); // start disabled until checkbox is ticked
        check.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                field.setEnabled(true);
                field.requestFocus();
            } else {
                field.setEnabled(false);
                field.setText("");
            }
        });
    }

   
    private boolean validateQuantity(JCheckBox check, JTextField field, String itemName) {
        if (check.isSelected()) {
            if (field.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null,
                    "Please enter quantity for " + itemName + ".",
                    "Missing Quantity",
                    JOptionPane.WARNING_MESSAGE);
                return false;
            }
            try {
                Integer.parseInt(field.getText());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,
                    "Quantity for " + itemName + " must be a valid integer.",
                    "Invalid Quantity",
                    JOptionPane.ERROR_MESSAGE);
                return false;
            }
        }
        return true;
    }

   
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Cafe_Ordering_System frame = new Cafe_Ordering_System();
                    frame.setLocationRelativeTo(null);
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

   
    public Cafe_Ordering_System() {

        setTitle("Cafe Ordering System");
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 650, 768);

        // ── Main panel setup ──────────────────────────────────────────────────
        contentPaneCfSystem = new JPanel();
        contentPaneCfSystem.setBackground(Color.DARK_GRAY);
        contentPaneCfSystem.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPaneCfSystem.setLayout(null);
        setContentPane(contentPaneCfSystem);

        // ── Title bar ─────────────────────────────────────────────────────────
        JLabel lblTitle = new JLabel("Cafe Ordering System", loadIcon("src/icons/coffee.png"), JLabel.LEFT);
        lblTitle.setForeground(new Color(255, 255, 255));
        lblTitle.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 20));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitle.setBackground(new Color(160, 82, 45));
        lblTitle.setOpaque(true);
        lblTitle.setBounds(0, 0, 634, 40);
        contentPaneCfSystem.add(lblTitle);

        // ── Vertical separator dividing menu from order panel ─────────────────
        JSeparator separatorMain = new JSeparator();
        separatorMain.setBackground(new Color(153, 153, 153));
        separatorMain.setOrientation(SwingConstants.VERTICAL);
        separatorMain.setBounds(387, 40, 13, 721);
        contentPaneCfSystem.add(separatorMain);


        // ═════════════════════════════════════════════════════════════════════
        // SECTION: COFFEE
        // ═════════════════════════════════════════════════════════════════════

        JLabel lblCoffee = new JLabel("Coffee", loadIcon("src/icons/coffee.png"), SwingConstants.CENTER);
        lblCoffee.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        lblCoffee.setForeground(new Color(139, 69, 19));
        lblCoffee.setBackground(new Color(255, 255, 224));
        lblCoffee.setBounds(10, 51, 75, 23);
        lblCoffee.setOpaque(true);
        contentPaneCfSystem.add(lblCoffee);

        // ── Espresso ──────────────────────────────────────────────────────────
        JCheckBox cbEspresso = new JCheckBox("Espresso");
        cbEspresso.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        cbEspresso.setForeground(new Color(255, 255, 255));
        cbEspresso.setBounds(6, 90, 75, 15);
        cbEspresso.setOpaque(false);
        cbEspresso.setFocusPainted(false);
        contentPaneCfSystem.add(cbEspresso);

        JLabel lblEspressoPrice = makePrice("₱90");
        lblEspressoPrice.setBounds(73, 90, 28, 14);
        contentPaneCfSystem.add(lblEspressoPrice);

        tfEspressoQty = new JTextField();
        tfEspressoQty.setEditable(true);
        tfEspressoQty.setBackground(new Color(51, 51, 51));
        tfEspressoQty.setHorizontalAlignment(SwingConstants.CENTER);
        tfEspressoQty.setForeground(new Color(255, 255, 255));
        tfEspressoQty.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        tfEspressoQty.setBounds(145, 85, 54, 20);
        tfEspressoQty.setColumns(10);
        contentPaneCfSystem.add(tfEspressoQty);
        checkbox(cbEspresso, tfEspressoQty);

        // ── Cappuccino ────────────────────────────────────────────────────────
        JCheckBox cbCappuccino = new JCheckBox("Cappuccino");
        cbCappuccino.setOpaque(false);
        cbCappuccino.setForeground(Color.WHITE);
        cbCappuccino.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        cbCappuccino.setFocusPainted(false);
        cbCappuccino.setBounds(6, 120, 79, 15);
        contentPaneCfSystem.add(cbCappuccino);

        JLabel lblCappucinoPrice = new JLabel("₱130");
        lblCappucinoPrice.setForeground(new Color(211, 211, 211));
        lblCappucinoPrice.setFont(new Font("Dialog", Font.PLAIN, 9));
        lblCappucinoPrice.setBounds(83, 120, 28, 14);
        contentPaneCfSystem.add(lblCappucinoPrice);

        tfCappuccinoQty = new JTextField();
        tfCappuccinoQty.setHorizontalAlignment(SwingConstants.CENTER);
        tfCappuccinoQty.setForeground(new Color(255, 255, 255));
        tfCappuccinoQty.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        tfCappuccinoQty.setColumns(10);
        tfCappuccinoQty.setBackground(new Color(51, 51, 51));
        tfCappuccinoQty.setBounds(145, 115, 54, 20);
        contentPaneCfSystem.add(tfCappuccinoQty);
        checkbox(cbCappuccino, tfCappuccinoQty);

        // ── Americano ─────────────────────────────────────────────────────────
        JCheckBox cbAmericano = new JCheckBox("Americano");
        cbAmericano.setOpaque(false);
        cbAmericano.setForeground(Color.WHITE);
        cbAmericano.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        cbAmericano.setFocusPainted(false);
        cbAmericano.setBounds(205, 90, 79, 15);
        contentPaneCfSystem.add(cbAmericano);

        JLabel lblAmericanoPrice = new JLabel("₱110");
        lblAmericanoPrice.setForeground(new Color(211, 211, 211));
        lblAmericanoPrice.setFont(new Font("Dialog", Font.PLAIN, 9));
        lblAmericanoPrice.setBounds(280, 90, 28, 14);
        contentPaneCfSystem.add(lblAmericanoPrice);

        tfAmericanoQty = new JTextField();
        tfAmericanoQty.setHorizontalAlignment(SwingConstants.CENTER);
        tfAmericanoQty.setForeground(new Color(255, 255, 255));
        tfAmericanoQty.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        tfAmericanoQty.setEnabled(false);
        tfAmericanoQty.setEditable(true);
        tfAmericanoQty.setColumns(10);
        tfAmericanoQty.setBackground(new Color(51, 51, 51));
        tfAmericanoQty.setBounds(323, 85, 54, 20);
        contentPaneCfSystem.add(tfAmericanoQty);
        checkbox(cbAmericano, tfAmericanoQty);

        // ── Caramel Macchiato ─────────────────────────────────────────────────
        JCheckBox cbCaramelMacchiato = new JCheckBox("Caramel Macchiato");
        cbCaramelMacchiato.setOpaque(false);
        cbCaramelMacchiato.setForeground(Color.WHITE);
        cbCaramelMacchiato.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        cbCaramelMacchiato.setFocusPainted(false);
        cbCaramelMacchiato.setBounds(6, 151, 114, 15);
        contentPaneCfSystem.add(cbCaramelMacchiato);

        JLabel lblCaramelMacchiatoPrice = new JLabel("₱155");
        lblCaramelMacchiatoPrice.setForeground(new Color(211, 211, 211));
        lblCaramelMacchiatoPrice.setFont(new Font("Dialog", Font.PLAIN, 9));
        lblCaramelMacchiatoPrice.setBounds(119, 151, 28, 14);
        contentPaneCfSystem.add(lblCaramelMacchiatoPrice);

        tfCaramelMacchiatoQty = new JTextField();
        tfCaramelMacchiatoQty.setHorizontalAlignment(SwingConstants.CENTER);
        tfCaramelMacchiatoQty.setForeground(new Color(255, 255, 255));
        tfCaramelMacchiatoQty.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        tfCaramelMacchiatoQty.setColumns(10);
        tfCaramelMacchiatoQty.setBackground(new Color(51, 51, 51));
        tfCaramelMacchiatoQty.setBounds(145, 146, 54, 20);
        contentPaneCfSystem.add(tfCaramelMacchiatoQty);
        checkbox(cbCaramelMacchiato, tfCaramelMacchiatoQty);

        // ── Mocha ─────────────────────────────────────────────────────────────
        JCheckBox cbMocha = new JCheckBox("Mocha");
        cbMocha.setOpaque(false);
        cbMocha.setForeground(Color.WHITE);
        cbMocha.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        cbMocha.setFocusPainted(false);
        cbMocha.setBounds(205, 116, 63, 15);
        contentPaneCfSystem.add(cbMocha);

        JLabel lblMochaPrice = new JLabel("₱145");
        lblMochaPrice.setForeground(new Color(211, 211, 211));
        lblMochaPrice.setFont(new Font("Dialog", Font.PLAIN, 9));
        lblMochaPrice.setBounds(259, 116, 28, 14);
        contentPaneCfSystem.add(lblMochaPrice);

        tfMochaQty = new JTextField();
        tfMochaQty.setHorizontalAlignment(SwingConstants.CENTER);
        tfMochaQty.setForeground(new Color(255, 255, 255));
        tfMochaQty.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        tfMochaQty.setEnabled(false);
        tfMochaQty.setEditable(true);
        tfMochaQty.setColumns(10);
        tfMochaQty.setBackground(new Color(51, 51, 51));
        tfMochaQty.setBounds(323, 114, 54, 20);
        contentPaneCfSystem.add(tfMochaQty);
        checkbox(cbMocha, tfMochaQty);

        JSeparator separator1 = new JSeparator();
        separator1.setBounds(16, 173, 361, 15);
        contentPaneCfSystem.add(separator1);


        // ═════════════════════════════════════════════════════════════════════
        // SECTION: NON-COFFEE DRINKS
        // ═════════════════════════════════════════════════════════════════════

        JLabel lblNonCoffeeDrinks = new JLabel("Non-Coffee Drinks", loadIcon("src/icons/non-coffeedrinks.png"), SwingConstants.CENTER);
        lblNonCoffeeDrinks.setOpaque(true);
        lblNonCoffeeDrinks.setForeground(new Color(139, 69, 19));
        lblNonCoffeeDrinks.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        lblNonCoffeeDrinks.setBackground(new Color(255, 255, 224));
        lblNonCoffeeDrinks.setBounds(10, 185, 121, 23);
        contentPaneCfSystem.add(lblNonCoffeeDrinks);

        // ── Hot Chocolate ─────────────────────────────────────────────────────
        JCheckBox cbHotChocolate = new JCheckBox("Hot Chocolate");
        cbHotChocolate.setOpaque(false);
        cbHotChocolate.setForeground(Color.WHITE);
        cbHotChocolate.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        cbHotChocolate.setFocusPainted(false);
        cbHotChocolate.setBounds(6, 221, 100, 15);
        contentPaneCfSystem.add(cbHotChocolate);

        JLabel lblHotChocolatePrice = new JLabel("₱120");
        lblHotChocolatePrice.setForeground(new Color(211, 211, 211));
        lblHotChocolatePrice.setFont(new Font("Dialog", Font.PLAIN, 9));
        lblHotChocolatePrice.setBounds(98, 221, 28, 14);
        contentPaneCfSystem.add(lblHotChocolatePrice);

        tfHotChocolateQty = new JTextField();
        tfHotChocolateQty.setHorizontalAlignment(SwingConstants.CENTER);
        tfHotChocolateQty.setForeground(new Color(255, 255, 255));
        tfHotChocolateQty.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        tfHotChocolateQty.setColumns(10);
        tfHotChocolateQty.setBackground(new Color(51, 51, 51));
        tfHotChocolateQty.setBounds(136, 214, 54, 20);
        contentPaneCfSystem.add(tfHotChocolateQty);
        checkbox(cbHotChocolate, tfHotChocolateQty);

        // ── Strawberry Milk ───────────────────────────────────────────────────
        JCheckBox cbStrawberryMilk = new JCheckBox("Strawberry Milk");
        cbStrawberryMilk.setOpaque(false);
        cbStrawberryMilk.setForeground(Color.WHITE);
        cbStrawberryMilk.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        cbStrawberryMilk.setFocusPainted(false);
        cbStrawberryMilk.setBounds(6, 251, 105, 15);
        contentPaneCfSystem.add(cbStrawberryMilk);

        JLabel lblStrawberryMilkPrice = new JLabel("₱115");
        lblStrawberryMilkPrice.setForeground(new Color(211, 211, 211));
        lblStrawberryMilkPrice.setFont(new Font("Dialog", Font.PLAIN, 9));
        lblStrawberryMilkPrice.setBounds(108, 251, 28, 14);
        contentPaneCfSystem.add(lblStrawberryMilkPrice);

        tfStrawberryMilkQty = new JTextField();
        tfStrawberryMilkQty.setHorizontalAlignment(SwingConstants.CENTER);
        tfStrawberryMilkQty.setForeground(new Color(255, 255, 255));
        tfStrawberryMilkQty.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        tfStrawberryMilkQty.setColumns(10);
        tfStrawberryMilkQty.setBackground(new Color(51, 51, 51));
        tfStrawberryMilkQty.setBounds(136, 246, 54, 20);
        contentPaneCfSystem.add(tfStrawberryMilkQty);
        checkbox(cbStrawberryMilk, tfStrawberryMilkQty);

        // ── Matcha Latte ──────────────────────────────────────────────────────
        JCheckBox cbMatchaLatte = new JCheckBox("Matcha Latte");
        cbMatchaLatte.setOpaque(false);
        cbMatchaLatte.setForeground(Color.WHITE);
        cbMatchaLatte.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        cbMatchaLatte.setFocusPainted(false);
        cbMatchaLatte.setBounds(194, 221, 94, 15);
        contentPaneCfSystem.add(cbMatchaLatte);

        JLabel lblMatchaLattePrice = new JLabel("₱140");
        lblMatchaLattePrice.setForeground(new Color(211, 211, 211));
        lblMatchaLattePrice.setFont(new Font("Dialog", Font.PLAIN, 9));
        lblMatchaLattePrice.setBounds(280, 221, 28, 14);
        contentPaneCfSystem.add(lblMatchaLattePrice);

        tfMatchaLatteQty = new JTextField();
        tfMatchaLatteQty.setHorizontalAlignment(SwingConstants.CENTER);
        tfMatchaLatteQty.setForeground(new Color(255, 255, 255));
        tfMatchaLatteQty.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        tfMatchaLatteQty.setColumns(10);
        tfMatchaLatteQty.setBackground(new Color(51, 51, 51));
        tfMatchaLatteQty.setBounds(323, 214, 54, 20);
        contentPaneCfSystem.add(tfMatchaLatteQty);
        checkbox(cbMatchaLatte, tfMatchaLatteQty);

        // ── Fresh Lemonade ────────────────────────────────────────────────────
        JCheckBox cbFreshLemonade = new JCheckBox("Fresh Lemonade");
        cbFreshLemonade.setOpaque(false);
        cbFreshLemonade.setForeground(Color.WHITE);
        cbFreshLemonade.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        cbFreshLemonade.setFocusPainted(false);
        cbFreshLemonade.setBounds(194, 251, 114, 15);
        contentPaneCfSystem.add(cbFreshLemonade);

        JLabel lblFreshLemonadePrice = new JLabel("₱100");
        lblFreshLemonadePrice.setForeground(new Color(211, 211, 211));
        lblFreshLemonadePrice.setFont(new Font("Dialog", Font.PLAIN, 9));
        lblFreshLemonadePrice.setBounds(300, 251, 28, 14);
        contentPaneCfSystem.add(lblFreshLemonadePrice);

        tfFreshLemonade = new JTextField();
        tfFreshLemonade.setHorizontalAlignment(SwingConstants.CENTER);
        tfFreshLemonade.setForeground(new Color(255, 255, 255));
        tfFreshLemonade.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        tfFreshLemonade.setColumns(10);
        tfFreshLemonade.setBackground(new Color(51, 51, 51));
        tfFreshLemonade.setBounds(323, 246, 54, 20);
        contentPaneCfSystem.add(tfFreshLemonade);
        checkbox(cbFreshLemonade, tfFreshLemonade);

        JSeparator separator2 = new JSeparator();
        separator2.setBounds(16, 274, 361, 15);
        contentPaneCfSystem.add(separator2);


        // ═════════════════════════════════════════════════════════════════════
        // SECTION: PASTRIES
        // ═════════════════════════════════════════════════════════════════════

        JLabel lblPastries = new JLabel("Pastries", loadIcon("src/icons/pastries.png"), SwingConstants.CENTER);
        lblPastries.setOpaque(true);
        lblPastries.setForeground(new Color(139, 69, 19));
        lblPastries.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        lblPastries.setBackground(new Color(255, 255, 224));
        lblPastries.setBounds(10, 287, 75, 23);
        contentPaneCfSystem.add(lblPastries);

        // ── Croissant ─────────────────────────────────────────────────────────
        JCheckBox cbCroissant = new JCheckBox("Croissant");
        cbCroissant.setOpaque(false);
        cbCroissant.setForeground(Color.WHITE);
        cbCroissant.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        cbCroissant.setFocusPainted(false);
        cbCroissant.setBounds(6, 324, 75, 15);
        contentPaneCfSystem.add(cbCroissant);

        JLabel lblCroissantPrice = new JLabel("₱85");
        lblCroissantPrice.setForeground(new Color(211, 211, 211));
        lblCroissantPrice.setFont(new Font("Dialog", Font.PLAIN, 9));
        lblCroissantPrice.setBounds(73, 324, 28, 14);
        contentPaneCfSystem.add(lblCroissantPrice);

        tfCroissantQty = new JTextField();
        tfCroissantQty.setHorizontalAlignment(SwingConstants.CENTER);
        tfCroissantQty.setForeground(new Color(255, 255, 255));
        tfCroissantQty.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        tfCroissantQty.setColumns(10);
        tfCroissantQty.setBackground(new Color(51, 51, 51));
        tfCroissantQty.setBounds(145, 319, 54, 20);
        contentPaneCfSystem.add(tfCroissantQty);
        checkbox(cbCroissant, tfCroissantQty);

        // ── Blueberry Muffin ──────────────────────────────────────────────────
        JCheckBox cbBlueberryMuffin = new JCheckBox("Blueberry Muffin");
        cbBlueberryMuffin.setOpaque(false);
        cbBlueberryMuffin.setForeground(Color.WHITE);
        cbBlueberryMuffin.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        cbBlueberryMuffin.setFocusPainted(false);
        cbBlueberryMuffin.setBounds(6, 351, 114, 15);
        contentPaneCfSystem.add(cbBlueberryMuffin);

        JLabel lblBlueberryMuffinPrice = new JLabel("₱90");
        lblBlueberryMuffinPrice.setForeground(new Color(211, 211, 211));
        lblBlueberryMuffinPrice.setFont(new Font("Dialog", Font.PLAIN, 9));
        lblBlueberryMuffinPrice.setBounds(112, 351, 28, 14);
        contentPaneCfSystem.add(lblBlueberryMuffinPrice);

        tfBlueberryMuffinQty = new JTextField();
        tfBlueberryMuffinQty.setHorizontalAlignment(SwingConstants.CENTER);
        tfBlueberryMuffinQty.setForeground(new Color(255, 255, 255));
        tfBlueberryMuffinQty.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        tfBlueberryMuffinQty.setColumns(10);
        tfBlueberryMuffinQty.setBackground(new Color(51, 51, 51));
        tfBlueberryMuffinQty.setBounds(145, 348, 54, 20);
        contentPaneCfSystem.add(tfBlueberryMuffinQty);
        checkbox(cbBlueberryMuffin, tfBlueberryMuffinQty);

        // ── Cinnamon Roll ─────────────────────────────────────────────────────
        JCheckBox cbCinnamonRoll = new JCheckBox("Cinnamon Roll");
        cbCinnamonRoll.setOpaque(false);
        cbCinnamonRoll.setForeground(Color.WHITE);
        cbCinnamonRoll.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        cbCinnamonRoll.setFocusPainted(false);
        cbCinnamonRoll.setBounds(203, 327, 100, 15);
        contentPaneCfSystem.add(cbCinnamonRoll);

        JLabel lblCinnamonRollPrice = new JLabel("₱100");
        lblCinnamonRollPrice.setForeground(new Color(211, 211, 211));
        lblCinnamonRollPrice.setFont(new Font("Dialog", Font.PLAIN, 9));
        lblCinnamonRollPrice.setBounds(295, 327, 28, 14);
        contentPaneCfSystem.add(lblCinnamonRollPrice);

        tfCinnamonRollQty = new JTextField();
        tfCinnamonRollQty.setHorizontalAlignment(SwingConstants.CENTER);
        tfCinnamonRollQty.setForeground(new Color(255, 255, 255));
        tfCinnamonRollQty.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        tfCinnamonRollQty.setColumns(10);
        tfCinnamonRollQty.setBackground(new Color(51, 51, 51));
        tfCinnamonRollQty.setBounds(323, 319, 54, 20);
        contentPaneCfSystem.add(tfCinnamonRollQty);
        checkbox(cbCinnamonRoll, tfCinnamonRollQty);

        // ── Banana Bread ──────────────────────────────────────────────────────
        JCheckBox cbBananaBread = new JCheckBox("Banana Bread");
        cbBananaBread.setOpaque(false);
        cbBananaBread.setForeground(Color.WHITE);
        cbBananaBread.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        cbBananaBread.setFocusPainted(false);
        cbBananaBread.setBounds(203, 351, 94, 15);
        contentPaneCfSystem.add(cbBananaBread);

        JLabel lblBananaBreadPrice = new JLabel("₱80");
        lblBananaBreadPrice.setForeground(new Color(211, 211, 211));
        lblBananaBreadPrice.setFont(new Font("Dialog", Font.PLAIN, 9));
        lblBananaBreadPrice.setBounds(295, 352, 28, 14);
        contentPaneCfSystem.add(lblBananaBreadPrice);

        tfBananaBreadQty = new JTextField();
        tfBananaBreadQty.setHorizontalAlignment(SwingConstants.CENTER);
        tfBananaBreadQty.setForeground(new Color(255, 255, 255));
        tfBananaBreadQty.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        tfBananaBreadQty.setColumns(10);
        tfBananaBreadQty.setBackground(new Color(51, 51, 51));
        tfBananaBreadQty.setBounds(323, 348, 54, 20);
        contentPaneCfSystem.add(tfBananaBreadQty);
        checkbox(cbBananaBread, tfBananaBreadQty);

        // ── Chocolate Croissant ───────────────────────────────────────────────
        JCheckBox cbChocolateCroissant = new JCheckBox("Chocolate Croissant");
        cbChocolateCroissant.setOpaque(false);
        cbChocolateCroissant.setForeground(Color.WHITE);
        cbChocolateCroissant.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        cbChocolateCroissant.setFocusPainted(false);
        cbChocolateCroissant.setBounds(6, 381, 128, 15);
        contentPaneCfSystem.add(cbChocolateCroissant);

        JLabel lblChocolateCroissantPrice = new JLabel("₱95");
        lblChocolateCroissantPrice.setForeground(new Color(211, 211, 211));
        lblChocolateCroissantPrice.setFont(new Font("Dialog", Font.PLAIN, 9));
        lblChocolateCroissantPrice.setBounds(122, 381, 28, 14);
        contentPaneCfSystem.add(lblChocolateCroissantPrice);

        tfChocolateCroissantQty = new JTextField();
        tfChocolateCroissantQty.setHorizontalAlignment(SwingConstants.CENTER);
        tfChocolateCroissantQty.setForeground(new Color(255, 255, 255));
        tfChocolateCroissantQty.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        tfChocolateCroissantQty.setColumns(10);
        tfChocolateCroissantQty.setBackground(new Color(51, 51, 51));
        tfChocolateCroissantQty.setBounds(145, 378, 54, 20);
        contentPaneCfSystem.add(tfChocolateCroissantQty);
        checkbox(cbChocolateCroissant, tfChocolateCroissantQty);

        JSeparator separator3 = new JSeparator();
        separator3.setBounds(16, 403, 361, 15);
        contentPaneCfSystem.add(separator3);


        // ═════════════════════════════════════════════════════════════════════
        // SECTION: DESSERTS
        // ═════════════════════════════════════════════════════════════════════

        JLabel lblDesserts = new JLabel("Desserts", loadIcon("src/icons/dessert.png"), SwingConstants.CENTER);
        lblDesserts.setOpaque(true);
        lblDesserts.setForeground(new Color(139, 69, 19));
        lblDesserts.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        lblDesserts.setBackground(new Color(255, 255, 224));
        lblDesserts.setBounds(10, 415, 75, 23);
        contentPaneCfSystem.add(lblDesserts);

        // ── Cheesecake ────────────────────────────────────────────────────────
        JCheckBox cbCheesecake = new JCheckBox("Cheesecake");
        cbCheesecake.setOpaque(false);
        cbCheesecake.setForeground(Color.WHITE);
        cbCheesecake.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        cbCheesecake.setFocusPainted(false);
        cbCheesecake.setBounds(6, 453, 95, 15);
        contentPaneCfSystem.add(cbCheesecake);

        JLabel lblCheesecakePrice = new JLabel("₱150");
        lblCheesecakePrice.setForeground(new Color(211, 211, 211));
        lblCheesecakePrice.setFont(new Font("Dialog", Font.PLAIN, 9));
        lblCheesecakePrice.setBounds(92, 453, 28, 14);
        contentPaneCfSystem.add(lblCheesecakePrice);

        tfCheesecakePrice = new JTextField();
        tfCheesecakePrice.setHorizontalAlignment(SwingConstants.CENTER);
        tfCheesecakePrice.setForeground(new Color(255, 255, 255));
        tfCheesecakePrice.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        tfCheesecakePrice.setColumns(10);
        tfCheesecakePrice.setBackground(new Color(51, 51, 51));
        tfCheesecakePrice.setBounds(145, 450, 54, 20);
        contentPaneCfSystem.add(tfCheesecakePrice);
        checkbox(cbCheesecake, tfCheesecakePrice);

        // ── Chocolate Cake ────────────────────────────────────────────────────
        JCheckBox cbChocolateCake = new JCheckBox("Chocolate Cake");
        cbChocolateCake.setOpaque(false);
        cbChocolateCake.setForeground(Color.WHITE);
        cbChocolateCake.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        cbChocolateCake.setFocusPainted(false);
        cbChocolateCake.setBounds(6, 483, 105, 15);
        contentPaneCfSystem.add(cbChocolateCake);

        JLabel lblChocolateCakePrice = new JLabel("₱140");
        lblChocolateCakePrice.setForeground(new Color(211, 211, 211));
        lblChocolateCakePrice.setFont(new Font("Dialog", Font.PLAIN, 9));
        lblChocolateCakePrice.setBounds(105, 484, 28, 14);
        contentPaneCfSystem.add(lblChocolateCakePrice);

        tfChocolateCakeQty = new JTextField();
        tfChocolateCakeQty.setHorizontalAlignment(SwingConstants.CENTER);
        tfChocolateCakeQty.setForeground(new Color(255, 255, 255));
        tfChocolateCakeQty.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        tfChocolateCakeQty.setColumns(10);
        tfChocolateCakeQty.setBackground(new Color(51, 51, 51));
        tfChocolateCakeQty.setBounds(145, 480, 54, 20);
        contentPaneCfSystem.add(tfChocolateCakeQty);
        checkbox(cbChocolateCake, tfChocolateCakeQty);

        // ── Ice Cream ─────────────────────────────────────────────────────────
        JCheckBox cbIceCream = new JCheckBox("Ice Cream");
        cbIceCream.setOpaque(false);
        cbIceCream.setForeground(Color.WHITE);
        cbIceCream.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        cbIceCream.setFocusPainted(false);
        cbIceCream.setBounds(6, 513, 75, 15);
        contentPaneCfSystem.add(cbIceCream);

        JLabel lblIceCreamPrice = new JLabel("₱110");
        lblIceCreamPrice.setForeground(new Color(211, 211, 211));
        lblIceCreamPrice.setFont(new Font("Dialog", Font.PLAIN, 9));
        lblIceCreamPrice.setBounds(83, 513, 28, 14);
        contentPaneCfSystem.add(lblIceCreamPrice);

        tfIceCreamQty = new JTextField();
        tfIceCreamQty.setHorizontalAlignment(SwingConstants.CENTER);
        tfIceCreamQty.setForeground(new Color(255, 255, 255));
        tfIceCreamQty.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        tfIceCreamQty.setColumns(10);
        tfIceCreamQty.setBackground(new Color(51, 51, 51));
        tfIceCreamQty.setBounds(145, 510, 54, 20);
        contentPaneCfSystem.add(tfIceCreamQty);
        checkbox(cbIceCream, tfIceCreamQty);

        // ── Brownies ──────────────────────────────────────────────────────────
        JCheckBox cbBrownies = new JCheckBox("Brownies");
        cbBrownies.setOpaque(false);
        cbBrownies.setForeground(Color.WHITE);
        cbBrownies.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        cbBrownies.setFocusPainted(false);
        cbBrownies.setBounds(205, 453, 79, 15);
        contentPaneCfSystem.add(cbBrownies);

        JLabel lblBrowniesPrice = new JLabel("₱90");
        lblBrowniesPrice.setForeground(new Color(211, 211, 211));
        lblBrowniesPrice.setFont(new Font("Dialog", Font.PLAIN, 9));
        lblBrowniesPrice.setBounds(280, 454, 28, 14);
        contentPaneCfSystem.add(lblBrowniesPrice);

        tfBrowniesQty = new JTextField();
        tfBrowniesQty.setHorizontalAlignment(SwingConstants.CENTER);
        tfBrowniesQty.setForeground(new Color(255, 255, 255));
        tfBrowniesQty.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        tfBrowniesQty.setColumns(10);
        tfBrowniesQty.setBackground(new Color(51, 51, 51));
        tfBrowniesQty.setBounds(323, 450, 54, 20);
        contentPaneCfSystem.add(tfBrowniesQty);
        checkbox(cbBrownies, tfBrowniesQty);

        // ── Donuts ────────────────────────────────────────────────────────────
        JCheckBox cbDonuts = new JCheckBox("Donuts");
        cbDonuts.setOpaque(false);
        cbDonuts.setForeground(Color.WHITE);
        cbDonuts.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        cbDonuts.setFocusPainted(false);
        cbDonuts.setBounds(205, 483, 79, 15);
        contentPaneCfSystem.add(cbDonuts);

        JLabel lblDonutsPrice = new JLabel("₱75");
        lblDonutsPrice.setForeground(new Color(211, 211, 211));
        lblDonutsPrice.setFont(new Font("Dialog", Font.PLAIN, 9));
        lblDonutsPrice.setBounds(280, 483, 28, 14);
        contentPaneCfSystem.add(lblDonutsPrice);

        tfDonutsQty = new JTextField();
        tfDonutsQty.setHorizontalAlignment(SwingConstants.CENTER);
        tfDonutsQty.setForeground(new Color(255, 255, 255));
        tfDonutsQty.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        tfDonutsQty.setColumns(10);
        tfDonutsQty.setBackground(new Color(51, 51, 51));
        tfDonutsQty.setBounds(323, 480, 54, 20);
        contentPaneCfSystem.add(tfDonutsQty);
        checkbox(cbDonuts, tfDonutsQty);

        JSeparator separator4 = new JSeparator();
        separator4.setBounds(16, 535, 361, 15);
        contentPaneCfSystem.add(separator4);


        // ═════════════════════════════════════════════════════════════════════
        // SECTION: OPTIONAL ADD-ONS
        // ═════════════════════════════════════════════════════════════════════

        JLabel lblAddOns = new JLabel("Optional Add-ons", loadIcon("src/icons/addons.png"), SwingConstants.CENTER);
        lblAddOns.setOpaque(true);
        lblAddOns.setForeground(new Color(139, 69, 19));
        lblAddOns.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        lblAddOns.setBackground(new Color(255, 255, 224));
        lblAddOns.setBounds(10, 548, 121, 23);
        contentPaneCfSystem.add(lblAddOns);

        // ── Extra Shot of Espresso ────────────────────────────────────────────
        JCheckBox cbExtraShot = new JCheckBox("Extra Shot of Espresso");
        cbExtraShot.setOpaque(false);
        cbExtraShot.setForeground(Color.WHITE);
        cbExtraShot.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        cbExtraShot.setFocusPainted(false);
        cbExtraShot.setBounds(10, 588, 137, 15);
        contentPaneCfSystem.add(cbExtraShot);

        JLabel lblExtraShotPrice = new JLabel("₱40");
        lblExtraShotPrice.setForeground(new Color(211, 211, 211));
        lblExtraShotPrice.setFont(new Font("Dialog", Font.PLAIN, 9));
        lblExtraShotPrice.setBounds(145, 588, 28, 14);
        contentPaneCfSystem.add(lblExtraShotPrice);

        tfExtraShotQty = new JTextField();
        tfExtraShotQty.setHorizontalAlignment(SwingConstants.CENTER);
        tfExtraShotQty.setForeground(new Color(255, 255, 255));
        tfExtraShotQty.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        tfExtraShotQty.setColumns(10);
        tfExtraShotQty.setBackground(new Color(51, 51, 51));
        tfExtraShotQty.setBounds(183, 585, 54, 20);
        contentPaneCfSystem.add(tfExtraShotQty);
        checkbox(cbExtraShot, tfExtraShotQty);

        // ── Extra Syrup ───────────────────────────────────────────────────────
        JCheckBox cbExtraSyrup = new JCheckBox("Extra Syrup");
        cbExtraSyrup.setOpaque(false);
        cbExtraSyrup.setForeground(Color.WHITE);
        cbExtraSyrup.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        cbExtraSyrup.setFocusPainted(false);
        cbExtraSyrup.setBounds(10, 618, 94, 15);
        contentPaneCfSystem.add(cbExtraSyrup);

        JLabel lblExtraSyrupPrice = new JLabel("₱20");
        lblExtraSyrupPrice.setForeground(new Color(211, 211, 211));
        lblExtraSyrupPrice.setFont(new Font("Dialog", Font.PLAIN, 9));
        lblExtraSyrupPrice.setBounds(98, 618, 28, 14);
        contentPaneCfSystem.add(lblExtraSyrupPrice);

        tfExtraSyrupQty = new JTextField();
        tfExtraSyrupQty.setHorizontalAlignment(SwingConstants.CENTER);
        tfExtraSyrupQty.setForeground(new Color(255, 255, 255));
        tfExtraSyrupQty.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        tfExtraSyrupQty.setColumns(10);
        tfExtraSyrupQty.setBackground(new Color(51, 51, 51));
        tfExtraSyrupQty.setBounds(183, 615, 54, 20);
        contentPaneCfSystem.add(tfExtraSyrupQty);
        checkbox(cbExtraSyrup, tfExtraSyrupQty);

        // ── Whipped Cream ─────────────────────────────────────────────────────
        JCheckBox cbWhippedCream = new JCheckBox("Whipped Cream");
        cbWhippedCream.setOpaque(false);
        cbWhippedCream.setForeground(Color.WHITE);
        cbWhippedCream.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        cbWhippedCream.setFocusPainted(false);
        cbWhippedCream.setBounds(10, 648, 110, 15);
        contentPaneCfSystem.add(cbWhippedCream);

        JLabel lblWhippedCreamPrice = new JLabel("₱25");
        lblWhippedCreamPrice.setForeground(new Color(211, 211, 211));
        lblWhippedCreamPrice.setFont(new Font("Dialog", Font.PLAIN, 9));
        lblWhippedCreamPrice.setBounds(119, 648, 28, 14);
        contentPaneCfSystem.add(lblWhippedCreamPrice);

        tfWhippedCreamQty = new JTextField();
        tfWhippedCreamQty.setHorizontalAlignment(SwingConstants.CENTER);
        tfWhippedCreamQty.setForeground(new Color(255, 255, 255));
        tfWhippedCreamQty.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        tfWhippedCreamQty.setColumns(10);
        tfWhippedCreamQty.setBackground(new Color(51, 51, 51));
        tfWhippedCreamQty.setBounds(183, 645, 54, 20);
        contentPaneCfSystem.add(tfWhippedCreamQty);
        checkbox(cbWhippedCream, tfWhippedCreamQty);

        // ── Extra Ice ─────────────────────────────────────────────────────────
        JCheckBox cbExtraIce = new JCheckBox("Extra Ice");
        cbExtraIce.setOpaque(false);
        cbExtraIce.setForeground(Color.WHITE);
        cbExtraIce.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        cbExtraIce.setFocusPainted(false);
        cbExtraIce.setBounds(10, 678, 75, 15);
        contentPaneCfSystem.add(cbExtraIce);

        JLabel lblExtraIcePrice = new JLabel("₱10");
        lblExtraIcePrice.setForeground(new Color(211, 211, 211));
        lblExtraIcePrice.setFont(new Font("Dialog", Font.PLAIN, 9));
        lblExtraIcePrice.setBounds(83, 678, 28, 14);
        contentPaneCfSystem.add(lblExtraIcePrice);

        tfExtraIceQty = new JTextField();
        tfExtraIceQty.setHorizontalAlignment(SwingConstants.CENTER);
        tfExtraIceQty.setForeground(new Color(255, 255, 255));
        tfExtraIceQty.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        tfExtraIceQty.setColumns(10);
        tfExtraIceQty.setBackground(new Color(51, 51, 51));
        tfExtraIceQty.setBounds(183, 675, 54, 20);
        contentPaneCfSystem.add(tfExtraIceQty);
        checkbox(cbExtraIce, tfExtraIceQty);

        // ── Upgrade to Large Size ─────────────────────────────────────────────
        JCheckBox cbUpgradeSize = new JCheckBox("Upgrade to Large Size");
        cbUpgradeSize.setOpaque(false);
        cbUpgradeSize.setForeground(Color.WHITE);
        cbUpgradeSize.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        cbUpgradeSize.setFocusPainted(false);
        cbUpgradeSize.setBounds(10, 708, 137, 15);
        contentPaneCfSystem.add(cbUpgradeSize);

        JLabel lblUpgradeSizePrice = new JLabel("₱35");
        lblUpgradeSizePrice.setForeground(new Color(211, 211, 211));
        lblUpgradeSizePrice.setFont(new Font("Dialog", Font.PLAIN, 9));
        lblUpgradeSizePrice.setBounds(145, 709, 28, 14);
        contentPaneCfSystem.add(lblUpgradeSizePrice);

        tfUpgradeSizeQty = new JTextField();
        tfUpgradeSizeQty.setHorizontalAlignment(SwingConstants.CENTER);
        tfUpgradeSizeQty.setForeground(new Color(255, 255, 255));
        tfUpgradeSizeQty.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        tfUpgradeSizeQty.setColumns(10);
        tfUpgradeSizeQty.setBackground(new Color(51, 51, 51));
        tfUpgradeSizeQty.setBounds(183, 705, 54, 20);
        contentPaneCfSystem.add(tfUpgradeSizeQty);
        checkbox(cbUpgradeSize, tfUpgradeSizeQty);


        // ═════════════════════════════════════════════════════════════════════
        // SECTION: DISCOUNT (right panel)
        // ═════════════════════════════════════════════════════════════════════

        JLabel lblDiscount = new JLabel("Discount", loadIcon("src/icons/discount.png"), SwingConstants.CENTER);
        lblDiscount.setOpaque(true);
        lblDiscount.setForeground(new Color(139, 69, 19));
        lblDiscount.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        lblDiscount.setBackground(new Color(255, 255, 224));
        lblDiscount.setBounds(395, 51, 75, 23);
        contentPaneCfSystem.add(lblDiscount);

        // ── Student discount (10%) ────────────────────────────────────────────
        JRadioButton rdbtnStudent = new JRadioButton("Student");
        rdbtnStudent.setForeground(new Color(255, 255, 255));
        rdbtnStudent.setOpaque(false);
        rdbtnStudent.setFont(new Font("Trebuchet MS", Font.PLAIN, 10));
        rdbtnStudent.setBounds(395, 81, 63, 23);
        contentPaneCfSystem.add(rdbtnStudent);

        JLabel lblStudent = new JLabel("(%10)");
        lblStudent.setForeground(new Color(211, 211, 211));
        lblStudent.setFont(new Font("Dialog", Font.PLAIN, 9));
        lblStudent.setBounds(417, 99, 28, 14);
        contentPaneCfSystem.add(lblStudent);

        // ── Senior Citizen discount (20%) ─────────────────────────────────────
        JRadioButton rdbtnSeniorCitizen = new JRadioButton("Senior Citizen");
        rdbtnSeniorCitizen.setOpaque(false);
        rdbtnSeniorCitizen.setForeground(Color.WHITE);
        rdbtnSeniorCitizen.setFont(new Font("Trebuchet MS", Font.PLAIN, 10));
        rdbtnSeniorCitizen.setBounds(479, 81, 100, 23);
        contentPaneCfSystem.add(rdbtnSeniorCitizen);

        JLabel lblSeniorCitizen = new JLabel("(%20)");
        lblSeniorCitizen.setForeground(new Color(211, 211, 211));
        lblSeniorCitizen.setFont(new Font("Dialog", Font.PLAIN, 9));
        lblSeniorCitizen.setBounds(514, 99, 28, 14);
        contentPaneCfSystem.add(lblSeniorCitizen);

        // Group the discount radio buttons so only one can be selected at a time
        discountGroup = new ButtonGroup();
        discountGroup.add(rdbtnStudent);
        discountGroup.add(rdbtnSeniorCitizen);

        JSeparator separator5 = new JSeparator();
        separator5.setBounds(395, 120, 229, 15);
        contentPaneCfSystem.add(separator5);


        // ═════════════════════════════════════════════════════════════════════
        // SECTION: PAYMENT (right panel)
        // ═════════════════════════════════════════════════════════════════════

        JLabel lblPayment = new JLabel("Payment", loadIcon("src/icons/payment.png"), SwingConstants.CENTER);
        lblPayment.setOpaque(true);
        lblPayment.setForeground(new Color(139, 69, 19));
        lblPayment.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        lblPayment.setBackground(new Color(255, 255, 224));
        lblPayment.setBounds(395, 185, 75, 23);
        contentPaneCfSystem.add(lblPayment);

        // ── Due Amount (read-only, filled by Compute Total) ───────────────────
        JLabel lblDueAmount = new JLabel("Due Amount:");
        lblDueAmount.setForeground(new Color(204, 204, 204));
        lblDueAmount.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        lblDueAmount.setBounds(395, 224, 86, 14);
        contentPaneCfSystem.add(lblDueAmount);

        txtAa = new JTextField();
        txtAa.setForeground(new Color(204, 204, 204));
        txtAa.setHorizontalAlignment(SwingConstants.CENTER);
        txtAa.setFont(new Font("Dialog", Font.PLAIN, 13));
        txtAa.setEditable(false);
        txtAa.setBackground(new Color(51, 51, 51));
        txtAa.setBounds(479, 222, 145, 20);
        txtAa.setColumns(10);
        contentPaneCfSystem.add(txtAa);

        // ── Cash Amount (entered by cashier) ──────────────────────────────────
        JLabel lblCashAmount = new JLabel("Cash Amount:");
        lblCashAmount.setForeground(new Color(102, 204, 102));
        lblCashAmount.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        lblCashAmount.setBounds(395, 251, 86, 14);
        contentPaneCfSystem.add(lblCashAmount);

        textField = new JTextField();
        textField.setHorizontalAlignment(SwingConstants.CENTER);
        textField.setForeground(new Color(204, 204, 204));
        textField.setFont(new Font("Dialog", Font.PLAIN, 13));
        textField.setColumns(10);
        textField.setBackground(new Color(51, 51, 51));
        textField.setBounds(479, 249, 145, 20);
        contentPaneCfSystem.add(textField);

        JSeparator separator6 = new JSeparator();
        separator6.setBounds(395, 173, 229, 15);
        contentPaneCfSystem.add(separator6);

        JSeparator separator7 = new JSeparator();
        separator7.setBounds(395, 274, 229, 15);
        contentPaneCfSystem.add(separator7);


        // ═════════════════════════════════════════════════════════════════════
        // SECTION: ORDER SUMMARY / RECEIPT (right panel)
        // ═════════════════════════════════════════════════════════════════════

        JLabel lblReceipt = new JLabel("Order Summary/Receipt", loadIcon("src/icons/receipt.png"), SwingConstants.CENTER);
        lblReceipt.setOpaque(true);
        lblReceipt.setForeground(new Color(139, 69, 19));
        lblReceipt.setFont(new Font("Trebuchet MS", Font.BOLD, 10));
        lblReceipt.setBackground(new Color(255, 255, 224));
        lblReceipt.setBounds(395, 287, 159, 23);
        contentPaneCfSystem.add(lblReceipt);

        JScrollPane scrollPaneReceipt = new JScrollPane();
        scrollPaneReceipt.setBounds(395, 324, 229, 292);
        contentPaneCfSystem.add(scrollPaneReceipt);

        JTextArea textAreaReceipt = new JTextArea();
        textAreaReceipt.setFont(new Font("MS PGothic", Font.PLAIN, 13));
        textAreaReceipt.setLineWrap(true);
        scrollPaneReceipt.setViewportView(textAreaReceipt);

        JSeparator separator8 = new JSeparator();
        separator8.setBounds(395, 627, 229, 15);
        contentPaneCfSystem.add(separator8);


        // ═════════════════════════════════════════════════════════════════════
        // BUTTON: COMPUTE TOTAL
        // Sums up selected items, applies the selected discount (if any),
        // and displays the due amount in the txtAa field.
        // ═════════════════════════════════════════════════════════════════════

        JButton btnComputeTotal = new JButton("Compute Total");
        btnComputeTotal.setForeground(new Color(255, 255, 255));
        btnComputeTotal.setBackground(new Color(139, 69, 19));
        btnComputeTotal.setFont(new Font("Tw Cen MT Condensed Extra Bold", Font.PLAIN, 10));
        btnComputeTotal.setBounds(405, 135, 89, 23);
        contentPaneCfSystem.add(btnComputeTotal);

        btnComputeTotal.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                double total = 0;

                // Guard: at least one item must be selected
                if (!cbAmericano.isSelected() && !cbBananaBread.isSelected() && !cbBlueberryMuffin.isSelected() &&
                    !cbBrownies.isSelected() && !cbCappuccino.isSelected() && !cbCaramelMacchiato.isSelected() &&
                    !cbCheesecake.isSelected() && !cbChocolateCake.isSelected() && !cbChocolateCroissant.isSelected() &&
                    !cbCinnamonRoll.isSelected() && !cbCroissant.isSelected() && !cbDonuts.isSelected() &&
                    !cbEspresso.isSelected() && !cbExtraIce.isSelected() && !cbExtraShot.isSelected() &&
                    !cbExtraSyrup.isSelected() && !cbFreshLemonade.isSelected() && !cbHotChocolate.isSelected() &&
                    !cbIceCream.isSelected() && !cbMatchaLatte.isSelected() && !cbMocha.isSelected() &&
                    !cbStrawberryMilk.isSelected() && !cbUpgradeSize.isSelected() && !cbWhippedCream.isSelected())
                {
                    JOptionPane.showMessageDialog(null,
                        "Please select a product.",
                        "No Product Selected",
                        JOptionPane.WARNING_MESSAGE);
                    return;
                }

                try {
                    // Accumulate totals for each checked item (price × quantity)
                    if (cbEspresso.isSelected())
                        total += Integer.parseInt(tfEspressoQty.getText()) * 90;
                    if (cbCappuccino.isSelected())
                        total += Integer.parseInt(tfCappuccinoQty.getText()) * 130;
                    if (cbAmericano.isSelected())
                        total += Integer.parseInt(tfAmericanoQty.getText()) * 110;
                    if (cbCaramelMacchiato.isSelected())
                        total += Integer.parseInt(tfCaramelMacchiatoQty.getText()) * 155;
                    if (cbMocha.isSelected())
                        total += Integer.parseInt(tfMochaQty.getText()) * 145;
                    if (cbHotChocolate.isSelected())
                        total += Integer.parseInt(tfHotChocolateQty.getText()) * 120;
                    if (cbStrawberryMilk.isSelected())
                        total += Integer.parseInt(tfStrawberryMilkQty.getText()) * 115;
                    if (cbMatchaLatte.isSelected())
                        total += Integer.parseInt(tfMatchaLatteQty.getText()) * 140;
                    if (cbFreshLemonade.isSelected())
                        total += Integer.parseInt(tfFreshLemonade.getText()) * 100;
                    if (cbCroissant.isSelected())
                        total += Integer.parseInt(tfCroissantQty.getText()) * 85;
                    if (cbBlueberryMuffin.isSelected())
                        total += Integer.parseInt(tfBlueberryMuffinQty.getText()) * 90;
                    if (cbCinnamonRoll.isSelected())
                        total += Integer.parseInt(tfCinnamonRollQty.getText()) * 100;
                    if (cbBananaBread.isSelected())
                        total += Integer.parseInt(tfBananaBreadQty.getText()) * 80;
                    if (cbChocolateCroissant.isSelected())
                        total += Integer.parseInt(tfChocolateCroissantQty.getText()) * 95;
                    if (cbCheesecake.isSelected())
                        total += Integer.parseInt(tfCheesecakePrice.getText()) * 150;
                    if (cbChocolateCake.isSelected())
                        total += Integer.parseInt(tfChocolateCakeQty.getText()) * 140;
                    if (cbIceCream.isSelected())
                        total += Integer.parseInt(tfIceCreamQty.getText()) * 110;
                    if (cbBrownies.isSelected())
                        total += Integer.parseInt(tfBrowniesQty.getText()) * 90;
                    if (cbDonuts.isSelected())
                        total += Integer.parseInt(tfDonutsQty.getText()) * 75;
                    if (cbExtraShot.isSelected())
                        total += Integer.parseInt(tfExtraShotQty.getText()) * 40;
                    if (cbExtraSyrup.isSelected())
                        total += Integer.parseInt(tfExtraSyrupQty.getText()) * 20;
                    if (cbWhippedCream.isSelected())
                        total += Integer.parseInt(tfWhippedCreamQty.getText()) * 25;
                    if (cbExtraIce.isSelected())
                        total += Integer.parseInt(tfExtraIceQty.getText()) * 10;
                    if (cbUpgradeSize.isSelected())
                        total += Integer.parseInt(tfUpgradeSizeQty.getText()) * 35;

                    // Apply discount if applicable
                    if (rdbtnStudent.isSelected())
                        total = total * 0.90;       // 10% student discount
                    if (rdbtnSeniorCitizen.isSelected())
                        total = total * 0.80;       // 20% senior citizen discount

                    txtAa.setText("₱" + String.format("%.2f", total));

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null,
                        "Please enter a valid INTEGER quantity.",
                        "Invalid Quantity",
                        JOptionPane.ERROR_MESSAGE);
                    txtAa.setText("");
                }
            }
        });


        // ═════════════════════════════════════════════════════════════════════
        // BUTTON: PLACE ORDER
        // Validates all inputs, verifies cash sufficiency, computes change,
        // and prints the order receipt to the text area.
        // ═════════════════════════════════════════════════════════════════════

        JButton btnPlaceOrder = new JButton("Place Order");
        btnPlaceOrder.setForeground(Color.WHITE);
        btnPlaceOrder.setFont(new Font("Tw Cen MT Condensed Extra Bold", Font.PLAIN, 10));
        btnPlaceOrder.setBackground(new Color(139, 69, 19));
        btnPlaceOrder.setBounds(524, 134, 89, 23);
        contentPaneCfSystem.add(btnPlaceOrder);

        btnPlaceOrder.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                textAreaReceipt.setText(""); // clear any previous receipt

                // ── Validate all quantity fields ──────────────────────────────
                if (!validateQuantity(cbEspresso,           tfEspressoQty,          "Espresso"))           return;
                if (!validateQuantity(cbCappuccino,         tfCappuccinoQty,        "Cappuccino"))         return;
                if (!validateQuantity(cbAmericano,          tfAmericanoQty,         "Americano"))          return;
                if (!validateQuantity(cbCaramelMacchiato,   tfCaramelMacchiatoQty,  "Caramel Macchiato")) return;
                if (!validateQuantity(cbMocha,              tfMochaQty,             "Mocha"))              return;
                if (!validateQuantity(cbHotChocolate,       tfHotChocolateQty,      "Hot Chocolate"))      return;
                if (!validateQuantity(cbStrawberryMilk,     tfStrawberryMilkQty,    "Strawberry Milk"))    return;
                if (!validateQuantity(cbMatchaLatte,        tfMatchaLatteQty,       "Matcha Latte"))       return;
                if (!validateQuantity(cbFreshLemonade,      tfFreshLemonade,        "Fresh Lemonade"))     return;
                if (!validateQuantity(cbCroissant,          tfCroissantQty,         "Croissant"))          return;
                if (!validateQuantity(cbBlueberryMuffin,    tfBlueberryMuffinQty,   "Blueberry Muffin"))   return;
                if (!validateQuantity(cbCinnamonRoll,       tfCinnamonRollQty,      "Cinnamon Roll"))      return;
                if (!validateQuantity(cbBananaBread,        tfBananaBreadQty,       "Banana Bread"))       return;
                if (!validateQuantity(cbChocolateCroissant, tfChocolateCroissantQty,"Chocolate Croissant"))return;
                if (!validateQuantity(cbCheesecake,         tfCheesecakePrice,      "Cheesecake"))         return;
                if (!validateQuantity(cbChocolateCake,      tfChocolateCakeQty,     "Chocolate Cake"))     return;
                if (!validateQuantity(cbIceCream,           tfIceCreamQty,          "Ice Cream"))          return;
                if (!validateQuantity(cbBrownies,           tfBrowniesQty,          "Brownies"))           return;
                if (!validateQuantity(cbDonuts,             tfDonutsQty,            "Donuts"))             return;
                if (!validateQuantity(cbExtraShot,          tfExtraShotQty,         "Extra Shot"))         return;
                if (!validateQuantity(cbExtraSyrup,         tfExtraSyrupQty,        "Extra Syrup"))        return;
                if (!validateQuantity(cbWhippedCream,       tfWhippedCreamQty,      "Whipped Cream"))      return;
                if (!validateQuantity(cbExtraIce,           tfExtraIceQty,          "Extra Ice"))          return;
                if (!validateQuantity(cbUpgradeSize,        tfUpgradeSizeQty,       "Upgrade Size"))       return;

                // ── Ensure total has been computed ────────────────────────────
                if (txtAa.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                        "Please click COMPUTE TOTAL first.",
                        "Order Error",
                        JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // ── Ensure cash amount was entered ────────────────────────────
                if (textField.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                        "Please enter the cash amount.",
                        "Missing Cash",
                        JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // ── Parse and validate payment ────────────────────────────────
                double total;
                double cash;
                try {
                    total = Double.parseDouble(txtAa.getText().replace("₱", ""));
                    cash  = Double.parseDouble(textField.getText());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null,
                        "Invalid payment input.",
                        "Payment Error",
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (cash < total) {
                    JOptionPane.showMessageDialog(null,
                        "Insufficient cash amount.",
                        "Payment Error",
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }

                double change = cash - total;

                // ── Format current date and time ──────────────────────────────
                java.util.Date now = new java.util.Date();
                java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd  hh:mm a");
                String currentDateTime = sdf.format(now);

                // ── Build receipt header ──────────────────────────────────────
                textAreaReceipt.append("🧾 Order Summary / Receipt\n");
                textAreaReceipt.append("===========================\n");
                textAreaReceipt.append("  CAFE ORDERING SYSTEM\n");
                textAreaReceipt.append("===========================\n");
                textAreaReceipt.append("Date: " + currentDateTime + "\n");
                textAreaReceipt.append("---------------------------\n");
                textAreaReceipt.append("ITEM          QTY  SUBTOTAL\n");
                textAreaReceipt.append("---------------------------\n");

                // ── Append each ordered item ──────────────────────────────────
                if (cbEspresso.isSelected()) {
                    int qty = Integer.parseInt(tfEspressoQty.getText());
                    textAreaReceipt.append("Espresso      " + qty + "   ₱" + (qty * 90) + "\n");
                }
                if (cbCappuccino.isSelected()) {
                    int qty = Integer.parseInt(tfCappuccinoQty.getText());
                    textAreaReceipt.append("Cappuccino    " + qty + "   ₱" + (qty * 130) + "\n");
                }
                if (cbAmericano.isSelected()) {
                    int qty = Integer.parseInt(tfAmericanoQty.getText());
                    textAreaReceipt.append("Americano     " + qty + "   ₱" + (qty * 110) + "\n");
                }
                if (cbMocha.isSelected()) {
                    int qty = Integer.parseInt(tfMochaQty.getText());
                    textAreaReceipt.append("Mocha         " + qty + "   ₱" + (qty * 145) + "\n");
                }
                if (cbCroissant.isSelected()) {
                    int qty = Integer.parseInt(tfCroissantQty.getText());
                    textAreaReceipt.append("Croissant     " + qty + "   ₱" + (qty * 85) + "\n");
                }
                if (cbCheesecake.isSelected()) {
                    int qty = Integer.parseInt(tfCheesecakePrice.getText());
                    textAreaReceipt.append("Cheesecake    " + qty + "   ₱" + (qty * 150) + "\n");
                }
                if (cbExtraShot.isSelected()) {
                    int qty = Integer.parseInt(tfExtraShotQty.getText());
                    textAreaReceipt.append("Extra Shot    " + qty + "   ₱" + (qty * 40) + "\n");
                }
                if (cbExtraSyrup.isSelected()) {
                    int qty = Integer.parseInt(tfExtraSyrupQty.getText());
                    textAreaReceipt.append("Extra Syrup   " + qty + "   ₱" + (qty * 20) + "\n");
                }
                if (cbWhippedCream.isSelected()) {
                    int qty = Integer.parseInt(tfWhippedCreamQty.getText());
                    textAreaReceipt.append("WhippedCream  " + qty + "   ₱" + (qty * 25) + "\n");
                }
                if (cbExtraIce.isSelected()) {
                    int qty = Integer.parseInt(tfExtraIceQty.getText());
                    textAreaReceipt.append("Extra Ice     " + qty + "   ₱" + (qty * 10) + "\n");
                }
                if (cbUpgradeSize.isSelected()) {
                    int qty = Integer.parseInt(tfUpgradeSizeQty.getText());
                    textAreaReceipt.append("Large Upgrade " + qty + "   ₱" + (qty * 35) + "\n");
                }

                // ── Append payment summary ────────────────────────────────────
                textAreaReceipt.append("---------------------------\n");
                textAreaReceipt.append("TOTAL:  ₱" + String.format("%.2f", total)  + "\n");
                textAreaReceipt.append("Cash:   ₱" + cash                           + "\n");
                textAreaReceipt.append("Change: ₱" + String.format("%.2f", change) + "\n");
                textAreaReceipt.append("===========================\n");
                textAreaReceipt.append("   Thank you! Come again!\n");
                textAreaReceipt.append("===========================\n");
            }
        });


        // ═════════════════════════════════════════════════════════════════════
        // BUTTON: CLEAR ORDER
        // Resets all checkboxes, quantity fields, payment fields,
        // receipt area, and discount selection back to their default state.
        // ═════════════════════════════════════════════════════════════════════

        JButton btnClear = new JButton("Clear Order");
        btnClear.setForeground(Color.WHITE);
        btnClear.setFont(new Font("Tw Cen MT Condensed Extra Bold", Font.PLAIN, 10));
        btnClear.setBackground(new Color(153, 0, 0));
        btnClear.setBounds(475, 653, 89, 23);
        contentPaneCfSystem.add(btnClear);

        btnClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                // ── Deselect all item checkboxes ──────────────────────────────
                cbEspresso.setSelected(false);
                cbCappuccino.setSelected(false);
                cbAmericano.setSelected(false);
                cbCaramelMacchiato.setSelected(false);
                cbMocha.setSelected(false);
                cbHotChocolate.setSelected(false);
                cbStrawberryMilk.setSelected(false);
                cbMatchaLatte.setSelected(false);
                cbFreshLemonade.setSelected(false);
                cbCroissant.setSelected(false);
                cbBlueberryMuffin.setSelected(false);
                cbChocolateCroissant.setSelected(false);
                cbCinnamonRoll.setSelected(false);
                cbBananaBread.setSelected(false);
                cbCheesecake.setSelected(false);
                cbChocolateCake.setSelected(false);
                cbIceCream.setSelected(false);
                cbBrownies.setSelected(false);
                cbDonuts.setSelected(false);
                cbExtraShot.setSelected(false);
                cbExtraSyrup.setSelected(false);
                cbWhippedCream.setSelected(false);
                cbExtraIce.setSelected(false);
                cbUpgradeSize.setSelected(false);

                // ── Clear all quantity input fields ───────────────────────────
                tfEspressoQty.setText("");
                tfCappuccinoQty.setText("");
                tfAmericanoQty.setText("");
                tfCaramelMacchiatoQty.setText("");
                tfMochaQty.setText("");
                tfHotChocolateQty.setText("");
                tfStrawberryMilkQty.setText("");
                tfMatchaLatteQty.setText("");
                tfFreshLemonade.setText("");
                tfCroissantQty.setText("");
                tfBlueberryMuffinQty.setText("");
                tfChocolateCroissantQty.setText("");
                tfCinnamonRollQty.setText("");
                tfBananaBreadQty.setText("");
                tfCheesecakePrice.setText("");
                tfChocolateCakeQty.setText("");
                tfIceCreamQty.setText("");
                tfBrowniesQty.setText("");
                tfDonutsQty.setText("");
                tfExtraShotQty.setText("");
                tfExtraSyrupQty.setText("");
                tfWhippedCreamQty.setText("");
                tfExtraIceQty.setText("");
                tfUpgradeSizeQty.setText("");

                // ── Clear payment and receipt fields ──────────────────────────
                textField.setText("");
                txtAa.setText("");
                textAreaReceipt.setText("");

                // ── Reset discount selection ──────────────────────────────────
                rdbtnStudent.setSelected(false);
                rdbtnSeniorCitizen.setSelected(false);
            }
        });

    } 
}