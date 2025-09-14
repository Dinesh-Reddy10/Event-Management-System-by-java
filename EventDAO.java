import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EventDAO {
    private static final String URL = "jdbc:mysql://localhost:3306/eventdb";
    private static final String USER = "root";
    private static final String PASSWORD = "Dinesh2945+@"; // change to your password

    // Add Event
    public void addEvent(String name, String date, String location, String description) {
        String sql = "INSERT INTO events(name, date, location, description) VALUES (?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.setDate(2, Date.valueOf(date)); // yyyy-mm-dd format
            stmt.setString(3, location);
            stmt.setString(4, description);
            stmt.executeUpdate();
            System.out.println(" Event added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View Events
    public List<String> getAllEvents() {
        List<String> events = new ArrayList<>();
        String sql = "SELECT * FROM events";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                String event = rs.getInt("event_id") + " | " +
                               rs.getString("name") + " | " +
                               rs.getDate("date") + " | " +
                               rs.getString("location");
                events.add(event);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return events;
    }

    // Add Attendee
    public void addAttendee(int eventId, String name, String email) {
        String sql = "INSERT INTO attendees(event_id, name, email) VALUES (?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, eventId);
            stmt.setString(2, name);
            stmt.setString(3, email);
            stmt.executeUpdate();
            System.out.println(" Attendee added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View Attendees for an Event
    public void getAttendeesByEvent(int eventId) {
        String sql = "SELECT * FROM attendees WHERE event_id = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, eventId);
            ResultSet rs = stmt.executeQuery();
            System.out.println("\nAttendees for Event ID: " + eventId);
            while (rs.next()) {
                System.out.println(rs.getInt("attendee_id") + " | " +
                                   rs.getString("name") + " | " +
                                   rs.getString("email"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
