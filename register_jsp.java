package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class register_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("<!DOCTYPE html>\n");
      out.write("<html lang=\"en\">\n");
      out.write("<head>\n");
      out.write("    <meta charset=\"UTF-8\">\n");
      out.write("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
      out.write("\n");
      out.write("    <title>User Registration - HealthCare Access</title>\n");
      out.write("\n");
      out.write("    <link rel=\"stylesheet\"\n");
      out.write("          href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css\">\n");
      out.write("\n");
      out.write("    <style>\n");
      out.write("        body {\n");
      out.write("            background: linear-gradient(135deg, #e8f7ff, #f8fbff);\n");
      out.write("            min-height: 100vh;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .register-container {\n");
      out.write("            min-height: 100vh;\n");
      out.write("            display: flex;\n");
      out.write("            align-items: center;\n");
      out.write("            justify-content: center;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .register-card {\n");
      out.write("            width: 100%;\n");
      out.write("            max-width: 500px;\n");
      out.write("            background: white;\n");
      out.write("            padding: 35px;\n");
      out.write("            border-radius: 18px;\n");
      out.write("            box-shadow: 0 8px 30px rgba(0,0,0,0.10);\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .logo {\n");
      out.write("            font-size: 42px;\n");
      out.write("            text-align: center;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .title {\n");
      out.write("            color: #123b52;\n");
      out.write("            font-weight: bold;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .form-label {\n");
      out.write("            font-weight: 600;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .btn-register {\n");
      out.write("            width: 100%;\n");
      out.write("            padding: 12px;\n");
      out.write("            font-size: 17px;\n");
      out.write("            font-weight: bold;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .login-link {\n");
      out.write("            text-align: center;\n");
      out.write("            margin-top: 20px;\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("\n");
      out.write("<body>\n");
      out.write("\n");
      out.write("<div class=\"container register-container\">\n");
      out.write("\n");
      out.write("    <div class=\"register-card\">\n");
      out.write("\n");
      out.write("        <div class=\"logo\">?</div>\n");
      out.write("\n");
      out.write("        <h2 class=\"text-center title\">\n");
      out.write("            Create Account\n");
      out.write("        </h2>\n");
      out.write("\n");
      out.write("        <p class=\"text-center text-muted mb-4\">\n");
      out.write("            Register for HealthCare Access\n");
      out.write("        </p>\n");
      out.write("\n");
      out.write("        <!-- Registration Form -->\n");
      out.write("        <form action=\"RegisterServlet\" method=\"post\">\n");
      out.write("\n");
      out.write("            <!-- Full Name -->\n");
      out.write("            <div class=\"mb-3\">\n");
      out.write("                <label class=\"form-label\">\n");
      out.write("                    Full Name\n");
      out.write("                </label>\n");
      out.write("\n");
      out.write("                <input type=\"text\"\n");
      out.write("                       name=\"name\"\n");
      out.write("                       class=\"form-control\"\n");
      out.write("                       placeholder=\"Enter your full name\"\n");
      out.write("                       required>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            <!-- Email -->\n");
      out.write("            <div class=\"mb-3\">\n");
      out.write("                <label class=\"form-label\">\n");
      out.write("                    Email Address\n");
      out.write("                </label>\n");
      out.write("\n");
      out.write("                <input type=\"email\"\n");
      out.write("                       name=\"email\"\n");
      out.write("                       class=\"form-control\"\n");
      out.write("                       placeholder=\"Enter your email\"\n");
      out.write("                       required>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            <!-- Phone -->\n");
      out.write("            <div class=\"mb-3\">\n");
      out.write("                <label class=\"form-label\">\n");
      out.write("                    Phone Number\n");
      out.write("                </label>\n");
      out.write("\n");
      out.write("                <input type=\"tel\"\n");
      out.write("                       name=\"phone\"\n");
      out.write("                       class=\"form-control\"\n");
      out.write("                       placeholder=\"Enter your phone number\"\n");
      out.write("                       maxlength=\"15\"\n");
      out.write("                       required>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            <!-- Password -->\n");
      out.write("            <div class=\"mb-3\">\n");
      out.write("                <label class=\"form-label\">\n");
      out.write("                    Password\n");
      out.write("                </label>\n");
      out.write("\n");
      out.write("                <input type=\"password\"\n");
      out.write("                       name=\"password\"\n");
      out.write("                       class=\"form-control\"\n");
      out.write("                       placeholder=\"Create a password\"\n");
      out.write("                       required>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            <!-- Confirm Password -->\n");
      out.write("            <div class=\"mb-4\">\n");
      out.write("                <label class=\"form-label\">\n");
      out.write("                    Confirm Password\n");
      out.write("                </label>\n");
      out.write("\n");
      out.write("                <input type=\"password\"\n");
      out.write("                       name=\"confirmPassword\"\n");
      out.write("                       class=\"form-control\"\n");
      out.write("                       placeholder=\"Confirm your password\"\n");
      out.write("                       required>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            <!-- Register Button -->\n");
      out.write("            <button type=\"submit\"\n");
      out.write("                    class=\"btn btn-primary btn-register\">\n");
      out.write("                Create Account\n");
      out.write("            </button>\n");
      out.write("\n");
      out.write("        </form>\n");
      out.write("\n");
      out.write("        <div class=\"login-link\">\n");
      out.write("            Already have an account?\n");
      out.write("            <a href=\"login.jsp\">\n");
      out.write("                Login\n");
      out.write("            </a>\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("        <div class=\"text-center mt-3\">\n");
      out.write("            <a href=\"index.html\" class=\"text-decoration-none\">\n");
      out.write("                ? Back to Home\n");
      out.write("            </a>\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("</div>\n");
      out.write("\n");
      out.write("</body>\n");
      out.write("</html>");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
