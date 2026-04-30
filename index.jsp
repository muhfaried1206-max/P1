<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
    "http://www.w3.org/TR/html4/loose.dtd">

<html>
<head>
    <meta charset="UTF-8">
    <title>Payment Page</title>
</head>

<body>
    <h2>Payment Form</h2>

    <form action="PaymentController" method="post">

        <label>Amount:</label><br>
        <input type="text" name="amount"><br><br>

        <label>Payment Method:</label><br>
        <select name="method">
            <option value="credit">Credit Card</option>
            <option value="ewallet">E-Wallet</option>
        </select><br><br>

        <h3>Credit Card</h3>
        Card Number: <input type="text" name="cardNumber"><br>
        Card Holder: <input type="text" name="cardHolder"><br>
        Expiry Date: <input type="text" name="expiryDate"><br>
        CVV: <input type="text" name="cvv"><br><br>

        <h3>E-Wallet</h3>
        Wallet ID: <input type="text" name="walletId"><br>
        Phone Number: <input type="text" name="phoneNumber"><br>
        Provider:
        <select name="provider">
            <option value="OVO">OVO</option>
            <option value="Dana">Dana</option>
            <option value="GoPay">GoPay</option>
        </select><br><br>

        <button type="submit">Pay</button>
    </form>

</body>
</html>
