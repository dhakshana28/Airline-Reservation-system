import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class Front extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private static String loggedInUser;

    public Front() {
        setTitle("Login Page");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window

        JPanel panel = new JPanel(new GridLayout(3, 2));

        JLabel usernameLabel = new JLabel("Username:");
        usernameField = new JTextField();
        JLabel passwordLabel = new JLabel("Password:");
        passwordField = new JPasswordField();

        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(passwordLabel);
        panel.add(passwordField);

        JButton loginButton = new JButton("Login");
        JButton signupButton = new JButton("Signup");

        panel.add(loginButton);
        panel.add(signupButton);

        add(panel);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());
                if (loginUser(username, password)) {
                    loggedInUser = username;
                    dispose(); // Close the login window
                    showTicketReservationMenu();
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid username or password!", "Login Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        signupButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose(); // Close the login window
                showSignupPage();
            }
        });

        setVisible(true);
    }

    private void showSignupPage() {
        JFrame signupFrame = new JFrame("Signup Page");
        signupFrame.setSize(300, 150);
        signupFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        signupFrame.setLocationRelativeTo(null); // Center the window

        JPanel panel = new JPanel(new GridLayout(3, 2));

        JLabel usernameLabel = new JLabel("Username:");
        JTextField signupUsernameField = new JTextField();
        JLabel passwordLabel = new JLabel("Password:");
        JPasswordField signupPasswordField = new JPasswordField();

        panel.add(usernameLabel);
        panel.add(signupUsernameField);
        panel.add(passwordLabel);
        panel.add(signupPasswordField);

        JButton signupButton = new JButton("Signup");

        panel.add(signupButton);

        signupFrame.add(panel);

        signupButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = signupUsernameField.getText();
                String password = new String(signupPasswordField.getPassword());
                signupUser(username, password);
                signupFrame.dispose(); // Close the signup window
            }
        });

        signupFrame.setVisible(true);
    }

    private static boolean loginUser(String username, String password) {
        // Database connection and login logic here
        return true; // Placeholder for successful login, replace with actual logic
    }

    private static void signupUser(String username, String password) {
        // Database connection and signup logic here
    }

    private void showTicketReservationMenu() {
        JFrame bookingFrame = new JFrame("Ticket Reservation Menu");
        bookingFrame.setSize(400, 200);
        bookingFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        bookingFrame.setLocationRelativeTo(null); // Center the window

        JPanel panel = new JPanel(new GridLayout(2, 1));

        JButton bookTicketButton = new JButton("Book Ticket");
        JButton viewBookingsButton = new JButton("View Past Bookings");

        panel.add(bookTicketButton);
        panel.add(viewBookingsButton);

        bookingFrame.add(panel);

        bookTicketButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bookingFrame.dispose(); // Close the booking menu window
                showBookingPage();
            }
        });

        viewBookingsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bookingFrame.dispose(); // Close the booking menu window
                viewPastBookings();
            }
        });

        bookingFrame.setVisible(true);
    }

    private void showBookingPage() {
        JFrame bookingPageFrame = new JFrame("Booking Page");
        bookingPageFrame.setSize(400, 300);
        bookingPageFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        bookingPageFrame.setLocationRelativeTo(null); // Center the window

        JPanel panel = new JPanel(new GridLayout(7, 2));

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();
        JLabel passportLabel = new JLabel("Passport Number:");
        JTextField passportField = new JTextField();
        JLabel originLabel = new JLabel("From:");
        JTextField originField = new JTextField();
        JLabel destinationLabel = new JLabel("To:");
        JTextField destinationField = new JTextField();
        JLabel dateLabel = new JLabel("Date:");
        JTextField dateField = new JTextField();
        JLabel addressLabel = new JLabel("Address:");
        JTextField addressField = new JTextField();

        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(passportLabel);
        panel.add(passportField);
        panel.add(originLabel);
        panel.add(originField);
        panel.add(destinationLabel);
        panel.add(destinationField);
        panel.add(dateLabel);
        panel.add(dateField);
        panel.add(addressLabel);
        panel.add(addressField);

        JButton bookButton = new JButton("Book");

        panel.add(bookButton);

        bookingPageFrame.add(panel);

        bookButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Process booking
                String name = nameField.getText();
                String passport = passportField.getText();
                String origin = originField.getText();
                String destination = destinationField.getText();
                String date = dateField.getText();
                String address = addressField.getText();

                // Booking logic here

                // Close the booking page window
                bookingPageFrame.dispose();
            }
        });

        bookingPageFrame.setVisible(true);
    }

    private void viewPastBookings() {
        // Database connection and past bookings retrieval logic here
        // Display past bookings in a dialog
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Front();
            }
        });
    }
}
