<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<html>
<head>
    <title>Student Attendance Portal</title>
</head>
<body>
    <h2>Attendance Form</h2>
    <form action="AttendanceServlet" method="post">
        Student ID: <input type="text" name="student_id" required><br>
        Date: <input type="date" name="date" required><br>
        Status:
        <select name="status">
            <option value="Present">Present</option>
            <option value="Absent">Absent</option>
        </select><br>
        <input type="submit" value="Submit Attendance">
    </form>
</body>
</html>
