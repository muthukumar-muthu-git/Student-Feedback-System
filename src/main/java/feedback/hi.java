package feedback;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/Feedback")
public class hi extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        String name = request.getParameter("name");

        if (name != null) {

            String email = request.getParameter("email");

            session.setAttribute("name", name);
            session.setAttribute("email", email);

            RequestDispatcher rd =
                    request.getRequestDispatcher("rate.html");

            rd.forward(request, response);

        } else {

            String rating = request.getParameter("rating");
            String comments = request.getParameter("comments");

            response.setContentType("text/html;charset=UTF-8");

            PrintWriter out = response.getWriter();

            out.println("<html>");
            out.println("<head>");
            out.println("<title>Feedback Result</title>");
            out.println("<link rel='stylesheet' href='style.css'>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='container'>");

            out.println("<h2>Feedback Submitted</h2>");

            out.println("<p>Name: " +
                    escape(session.getAttribute("name")) + "</p>");

            out.println("<p>Email: " +
                    escape(session.getAttribute("email")) + "</p>");

            out.println("<p>Rating: " + escape(rating) + "</p>");

            out.println("<p>Comments: " + escape(comments) + "</p>");

            out.println("<h3>Thank You!</h3>");

            out.println("</div>");
            out.println("</body>");
            out.println("</html>");

            session.invalidate();
        }
    }

    private String escape(Object value) {
        if (value == null) return "";
        return value.toString()
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}