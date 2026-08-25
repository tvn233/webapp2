package murach.survey;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import murach.business.User;


public class SurveyServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Lấy dữ liệu gửi từ form
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String email = request.getParameter("email");
        String dateOfBirth = request.getParameter("dateOfBirth");
        String heardFrom = request.getParameter("heardFrom");

        String wantsAnnouncements = request.getParameter("wantsAnnouncements");
        if (wantsAnnouncements == null) {
            wantsAnnouncements = "No";
        } else {
            wantsAnnouncements = "Yes";
        }

        String emailAnnouncements = request.getParameter("emailAnnouncements");
        if (emailAnnouncements == null) {
            emailAnnouncements = "No";
        } else {
            emailAnnouncements = "Yes";
        }

        String contactBy = request.getParameter("contactBy");

        // Lưu dữ liệu vào đối tượng User
        User user = new User();
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmail(email);
        user.setDateOfBirth(dateOfBirth);
        user.setHeardFrom(heardFrom);
        user.setWantsAnnouncements(wantsAnnouncements);
        user.setEmailAnnouncements(emailAnnouncements);
        user.setContactBy(contactBy);

        // Lưu object user vào request
        request.setAttribute("user", user);

        // Chuyển hướng sang trang thanks.jsp
        String url = "/thanks.jsp";
        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}