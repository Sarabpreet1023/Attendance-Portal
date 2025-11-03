import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class AttendanceServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        String studentId = request.getParameter("student_id");
        String date = request.getParameter("date");
        String status = request.getParameter("status");

        // JDBC connection parameters
        String jdbcURL = "jdbc:mysql://localhost:3306/yourdbname";
        String dbUser = "dbuser";
        String dbPass = "dbpassword";

        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection conn = DriverManager.getConnection(jdbcURL, dbUser, dbPass);

            String sql = "INSERT INTO Attendance (student_id, date, status) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, studentId);
            stmt.setString(2, date);
            stmt.setString(3, status);

            int row = stmt.executeUpdate();

            if (row > 0) {
                response.sendRedirect("success.jsp");
            } else {
                response.getWriter().println("Failed to save attendance.");
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
