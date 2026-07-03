import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.Random;

class Pack extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton registerButton;
    private static final String DATABASE_URL = "jdbc:mysql://localhost:3306/yt";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Dinesh_1001";
    private static String loggedInUser;

    public Pack() {
        setTitle("Ticket Reservation System");
        setSize(400, 400); // Adjusted size for better visibility
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel loginPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        loginPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel usernameLabel = new JLabel("Username:");
        JLabel passwordLabel = new JLabel("Password:");
        usernameField = new JTextField(20);
        passwordField = new JPasswordField(20);

        loginButton = new JButton("Login");
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());
                if (loginUser(username, password)) {
                    loggedInUser = username;
                    JOptionPane.showMessageDialog(null, "Login successful! Welcome, " + username + "!");
                    showTicketReservationMenu();
                } else {
                    JOptionPane.showMessageDialog(null, "Login failed! Invalid username or password.");
                }
            }
        });

        registerButton = new JButton("Register");
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());
                signupUser(username, password);
            }
        });

        loginPanel.add(usernameLabel);
        loginPanel.add(usernameField);
        loginPanel.add(passwordLabel);
        loginPanel.add(passwordField);
        loginPanel.add(new JLabel());
        loginPanel.add(loginButton);
        loginPanel.add(new JLabel());
        loginPanel.add(registerButton);

        add(loginPanel);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private boolean loginUser(String username, String password) {
        try (Connection connection = DriverManager.getConnection(DATABASE_URL, USERNAME, PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM credentials WHERE Username = ? AND Passwd = ?")) {
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);
            ResultSet resultSet = preparedStatement.executeQuery();
            return resultSet.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private void signupUser(String username, String password) {
        try {
            Connection conn = DriverManager.getConnection(DATABASE_URL, USERNAME, PASSWORD);
            PreparedStatement statement = conn.prepareStatement("INSERT INTO credentials (Username, Passwd) VALUES (?, ?)");
            statement.setString(1, username);
            statement.setString(2, password);
            int rowsInserted = statement.executeUpdate();
            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(null, "Signup successful! User added to the database.");
            } else {
                JOptionPane.showMessageDialog(null, "Signup failed! Unable to add user to the database.");
            }
            statement.close();
            conn.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void showTicketReservationMenu() {
        JFrame bookingFrame = new JFrame("Booking Details");
        bookingFrame.setSize(600, 400); // Adjusted size for better visibility
        bookingFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel bookingPanel = new JPanel(new GridLayout(6, 2, 10, 10)); // Adjusted grid size
        bookingPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel nameLabel = new JLabel("Name:");
        JLabel passportLabel = new JLabel("Passport Number:");
        JLabel originLabel = new JLabel("Origin:");
        JLabel destinationLabel = new JLabel("Destination:");
        JLabel dateLabel = new JLabel("Date:");
        JLabel addressLabel = new JLabel("Address:");

        JTextField nameField = new JTextField(20);
        JTextField passportField = new JTextField(20);
        JTextField originField = new JTextField(20); // Added origin field
        JTextField destinationField = new JTextField(20); // Added destination field
        JTextField dateField = new JTextField(20);
        JTextField addressField = new JTextField(20);

        JButton bookButton = new JButton("Book Ticket");
        bookButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String passportNumber = passportField.getText();
                String origin = originField.getText();
                String destination = destinationField.getText();
                String date = dateField.getText();
                String address = addressField.getText();
                bookTicket(name, passportNumber, origin, destination, date, address);
            }
        });

        bookingPanel.add(nameLabel);
        bookingPanel.add(nameField);
        bookingPanel.add(passportLabel);
        bookingPanel.add(passportField);
        bookingPanel.add(originLabel);
        bookingPanel.add(originField);
        bookingPanel.add(destinationLabel);
        bookingPanel.add(destinationField);
        bookingPanel.add(dateLabel);
        bookingPanel.add(dateField);
        bookingPanel.add(addressLabel);
        bookingPanel.add(addressField);
        bookingPanel.add(new JLabel());
        bookingPanel.add(bookButton);

        bookingFrame.add(bookingPanel);

        bookingFrame.setLocationRelativeTo(null);
        bookingFrame.setVisible(true);
    }

    private void bookTicket(String name, String passportNumber, String origin, String destination, String date, String address) {
        try {
            Connection conn = DriverManager.getConnection(DATABASE_URL, USERNAME, PASSWORD);
            Random random = new Random();
            long ticketNumber = random.nextInt(900000000) + 1000000000;
            PreparedStatement statement = conn.prepareStatement("INSERT INTO reservations (Username, Name, PassportNumber, Origin, Destination, Date, Address, TicketNumber) VALUES (?, ?, ?, ?, ?, ?, ?, ?)");
            statement.setString(1, loggedInUser);
            statement.setString(2, name);
            statement.setString(3, passportNumber);
            statement.setString(4, origin);
            statement.setString(5, destination);
            statement.setString(6, date);
            statement.setString(7, address);
            statement.setLong(8, ticketNumber);
            int rowsInserted = statement.executeUpdate();
            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(null, "Ticket booked successfully for " + name + "! Ticket Number: " + ticketNumber);
            } else {
                JOptionPane.showMessageDialog(null, "Failed to book the ticket for " + name + "!");
            }
            statement.close();
            conn.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Pack();
            }
        });
    }
}
