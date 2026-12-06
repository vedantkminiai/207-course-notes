import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * Exercise (Chapter 4: GUIs with Swing) — matching a layout.
 *
 * Press ▶ on {@code main} to open the window. The form uses nested panels and
 * layout managers (see 4.2) to stack two labelled text fields vertically, with
 * the "Submit" and "Cancel" buttons centred in a row beneath them.
 *
 * There is no automated test for this exercise: you check it by running it and
 * comparing with the picture. See "4.5 Testing UI code" for why UI layout is
 * usually verified by eye rather than by a test.
 *
 * Relevant reading: 4.1 Creating and showing a window, 4.2 Java Swing visual
 * components.
 */
public class RegistrationForm {

  /**
   * Builds the form with one row per name field and a centred button row.
   *
   * @return the form's root panel
   */
  public static JPanel buildForm() {
    JPanel firstNameRow = new JPanel(new FlowLayout());
    firstNameRow.add(new JLabel("First name:"));
    firstNameRow.add(new JTextField(12));

    JPanel lastNameRow = new JPanel(new FlowLayout());
    lastNameRow.add(new JLabel("Last name:"));
    lastNameRow.add(new JTextField(12));

    JPanel fields = new JPanel(new GridLayout(2, 1));
    fields.add(firstNameRow);
    fields.add(lastNameRow);

    JPanel buttons = new JPanel(new FlowLayout());
    buttons.add(new JButton("Submit"));
    buttons.add(new JButton("Cancel"));

    JPanel panel = new JPanel(new BorderLayout());
    panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    panel.add(fields, BorderLayout.CENTER);
    panel.add(buttons, BorderLayout.SOUTH);
    return panel;
  }

  /** Shows the form in a window so you can compare it with the target picture. */
  public static void main(String[] args) {
    SwingUtilities.invokeLater(
        () -> {
          JFrame frame = new JFrame("Registration");
          frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          frame.setContentPane(buildForm());
          frame.pack();
          frame.setVisible(true);
        });
  }
}
