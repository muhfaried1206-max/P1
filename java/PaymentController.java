/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.RequestDispatcher;

/**
 *
 * @author aodmk
 */
@WebServlet(urlPatterns = {"/PaymentController"})
public class PaymentController extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String method = request.getParameter("method");
        double amount = Double.parseDouble(request.getParameter("amount"));

        Payment payment = null;
        String message;

        try {

            if ("credit".equals(method)) {
                CreditCardPayment cc = new CreditCardPayment();
                cc.setCardNumber(request.getParameter("cardNumber"));
                cc.setCardHolder(request.getParameter("cardHolder"));
                cc.setExpiryDate(request.getParameter("expiryDate"));
                cc.setCvv(request.getParameter("cvv"));
                payment = cc;

            } else if ("ewallet".equals(method)) {
                EWalletPayment ew = new EWalletPayment();
                ew.setWalletId(request.getParameter("walletId"));
                ew.setPhoneNumber(request.getParameter("phoneNumber"));
                ew.setProvider(request.getParameter("provider"));
                payment = ew;
            }

            if (payment == null) {
                throw new PaymentException("Metode pembayaran tidak valid");
            }

            payment.processPayment(amount);
            message = "Pembayaran BERHASIL";

        } catch (PaymentException e) {
            message = "Pembayaran GAGAL: " + e.getMessage();
        }

        request.setAttribute("message", message);
        RequestDispatcher rd = request.getRequestDispatcher("result.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("index.jsp");
    }
}
