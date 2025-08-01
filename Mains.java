import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.math.BigInteger;
import org.json.JSONObject;

public class Mains {
    public static void main(String[] args) throws IOException {
        // Read the content of the JSON file
        String content = new String(Files.readAllBytes(Paths.get("input.json")));
        
        // Parse the JSON content
        JSONObject json = new JSONObject(content);
        
        int k = json.getJSONObject("keys").getInt("k");

        BigInteger[] x_coords = new BigInteger[k];
        BigInteger[] y_coords = new BigInteger[k];

        // Decode the y-values and store the points
        for (int i = 0; i < k; i++) {
            String key = String.valueOf(i + 1);
            JSONObject point = json.getJSONObject(key);
            int base = Integer.parseInt(point.getString("base"));
            String value = point.getString("value");

            //System.out.println("Debug: x=" + key + ", base=" + base + ", value='" + value + "'");
            x_coords[i] = BigInteger.valueOf(i + 1);
            y_coords[i] = new BigInteger(value, base);
            //System.out.println("x = " + x_coords[i] + ", y = " + y_coords[i]);
        }

        // Calculate c using Lagrange Interpolation formula for P(0)
        BigInteger c = BigInteger.ZERO;

        for (int j = 0; j < k; j++) {
            BigInteger numerator = BigInteger.ONE;
            BigInteger denominator = BigInteger.ONE;
            
            for (int i = 0; i < k; i++) {
                if (i != j) {
                    numerator = numerator.multiply(x_coords[i].negate());
                    denominator = denominator.multiply(x_coords[j].subtract(x_coords[i]));
                }
            }
            
            BigInteger term = y_coords[j].multiply(numerator).divide(denominator);
            c = c.add(term);
        }
        
        System.out.println(c);
    }
}