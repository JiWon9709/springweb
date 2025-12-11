package org.zerock.springcoding.calc;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "inputController", urlPatterns = "/calc/input")
public class inputController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("InputController...doget...");
        RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/calc/input.jsp");
        dispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // getParameter -> 쿼리 스트링으로 전달되는 num1, num2 파라미터 처리
        String num1 = req.getParameter("num1");
        String num2 = req.getParameter("num2");

        // 포맷문자열 지원
        System.out.printf("num1 : %s \n", num1);
        System.out.printf("num2 : %s", num2);
        resp.sendRedirect("/index");
    }
}
