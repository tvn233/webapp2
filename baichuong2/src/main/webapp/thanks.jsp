<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Murach Survey Response</title>
    <link rel="stylesheet" href="styles/survey.css">
</head>
<body>
    <div class="container">
        <h1>Thanks for filling out our survey!</h1>
        <p>Here is the information that you entered:</p>

        <div style="margin-top: 20px; line-height: 1.8;">
            <p><strong>First Name:</strong> ${user.firstName}</p>
            <p><strong>Last Name:</strong> ${user.lastName}</p>
            <p><strong>Email:</strong> ${user.email}</p>
            <p><strong>Date of Birth:</strong> ${user.dateOfBirth}</p>
            <p><strong>How heard:</strong> ${user.heardFrom}</p>
            <p><strong>Receive announcements:</strong> ${user.wantsAnnouncements}</p>
            <p><strong>Email announcements:</strong> ${user.emailAnnouncements}</p>
            <p><strong>Contact by:</strong> ${user.contactBy}</p>
        </div>
    </div>
</body>
</html>