import java.util.UUID;
public class PaymentService {
    public static void main(String[] args) {
        try {
            // Expect 3 args: paymentId amountPaid totalAmount
            if (args.length < 3) {
                System.out.println("{\"status\":\"failed\",\"message\":\"missing arguments\"}");
                return;
            }

            int paymentId = Integer.parseInt(args[0]);
            double amountPaid = Double.parseDouble(args[1]);
            double totalAmount = Double.parseDouble(args[2]);

            String status = (Math.abs(amountPaid - totalAmount) < 0.01) ? "success" : "failed";
            String txn = UUID.randomUUID().toString();

            // Print JSON on stdout (Node will read this)
            System.out.println("{\"status\":\"" + status + "\",\"transactionId\":\"" + txn + "\",\"message\":\"Payment " + status + "\"}");
        } catch (Exception e) {
            // Always return JSON (so Node can parse it)
            String msg = e.getMessage() == null ? "error" : e.getMessage().replace("\"", "\\\"");
            System.out.println("{\"status\":\"failed\",\"message\":\"Exception: " + msg + "\"}");
        }
    }
}