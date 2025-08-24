package app;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

public class StudentDAO {

    public static void insert(Student s) throws SQLException {
        String sql = "INSERT INTO Student (ID, Name, Age, GPA, Address) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, s.getId());
            ps.setString(2, s.getName());
            ps.setInt(3, s.getAge());
            ps.setDouble(4, s.getGpa());
            ps.setString(5, s.getAddress());
            ps.executeUpdate();
        }
    }

    public static void update(Student s) throws SQLException {
        String sql = "UPDATE Student SET Name = ?, Age = ?, GPA = ?, Address = ? WHERE ID = ?";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setInt(2, s.getAge());
            ps.setDouble(3, s.getGpa());
            ps.setString(4, s.getAddress());
            ps.setInt(5, s.getId());
            ps.executeUpdate();
        }
    }

    public static void delete(int id) throws SQLException {
        String sql = "DELETE FROM Student WHERE ID = ?";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public static ObservableList<Student> getAll() throws SQLException {
        ObservableList<Student> list = FXCollections.observableArrayList();
        String sql = "SELECT ID, Name, Age, GPA, Address FROM Student ORDER BY ID";
        try (Connection con = DB.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Student s = new Student(
                        rs.getInt("ID"),
                        rs.getString("Name"),
                        rs.getInt("Age"),
                        rs.getDouble("GPA"),
                        rs.getString("Address")
                );
                list.add(s);
            }
        }
        return list;
    }
}
