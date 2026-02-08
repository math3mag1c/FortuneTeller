import javax.swing.*;
import java.awt.*;

public class FortuneTellerViewer {
    public static void main(String[] args) {
        System.out.println("Let's run the fortune teller!");
        FortuneTellerFrame fortuneTeller = new FortuneTellerFrame();
        fortuneTeller.setVisible(true);
        fortuneTeller.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fortuneTeller.setVisible(true);
        fortuneTeller.setResizable(false);
        fortuneTeller.setResizable(true);

        // setting the size of the main frame
        Toolkit tk = Toolkit.getDefaultToolkit();

        Dimension screenSize = tk.getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;

        int frameWidth = (int) (screenWidth * 0.75);
        int frameHeight = (screenHeight * 3 / 4);
        fortuneTeller.setSize(frameWidth, frameHeight);
        fortuneTeller.setLocationRelativeTo(null);
    }
}
