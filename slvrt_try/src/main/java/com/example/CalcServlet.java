package com.example;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/calculate")
public class CalcServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter writer = response.getWriter();

        String aParam = request.getParameter("a");
        String bParam = request.getParameter("b");
        String xParam = request.getParameter("x");

        writer.println("<html><body>");

        try {
            if (aParam != null && bParam != null) {
                double res = Double.parseDouble(aParam) * Double.parseDouble(bParam);
                writer.println("<h2>Результат a * b = " + res + "</h2>");
            }


            if (xParam != null) {
                double degrees = Double.parseDouble(xParam);
                double res = Math.tan(Math.toRadians(degrees));
                writer.println("<h2>Результат tan(" + degrees + "°) = " + res + "</h2>");
            }

            if (aParam == null && bParam == null && xParam == null) {
                writer.println("<h2>Параметры не найдены. Используйте ?a=5&b=4 или ?x=45</h2>");
            }

        } catch (Exception e) {
            writer.println("<h2 style='color:red;'>Ошибка: проверьте правильность ввода чисел!</h2>");
        }

        writer.println("</body></html>");
    }
}



