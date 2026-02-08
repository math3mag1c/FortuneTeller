import javax.swing.*;
import java.io.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public class FortuneTellerFrame extends JFrame {
    // This is the Constructor - it runs when you say 'new FortuneTellerFrame()'
    public FortuneTellerFrame() {
        // Use 'this' instead of 'frame' because this class IS the frame
        JPanel mainContainer = new JPanel();
        mainContainer.setLayout(new BoxLayout(mainContainer, BoxLayout.Y_AXIS));

        // top panel
        JPanel topContainer = new JPanel();

        File workingDirectory = new File(System.getProperty("user.dir"));
        ImageIcon labelIcon = new ImageIcon(workingDirectory.getAbsolutePath() + "/src/FortuneTeller.jpg");
        JLabel labelTop = new JLabel("Fortune Teller: Claire Voyant Veda", labelIcon, JLabel.CENTER);
        labelTop.setFont(new Font("SansSerif", Font.BOLD, 48));
        topContainer.add(labelTop);
        this.setIconImage(labelIcon.getImage());

        mainContainer.add(topContainer);
        topContainer.setLayout(new BoxLayout(topContainer, BoxLayout.Y_AXIS));



        // middle panel
        JPanel middleContainer = new JPanel();

        ArrayList<String> listOfFortunes = new ArrayList<>();

        // populating listOfFortunes
        listOfFortunes.add("You will find $100 on the ground today.");
        listOfFortunes.add("You will reconnect with an old friend today.");
        listOfFortunes.add("You will get a promotion (at work or otherwise) today.");
        listOfFortunes.add("Your car will be washed today.");
        listOfFortunes.add("You won't encounter any red lights today.");
        listOfFortunes.add("You will be caught speeding today.");
        listOfFortunes.add("You will do something you've been meaning to do for a while today.");
        listOfFortunes.add("You will learn something fascinating & new today.");
        listOfFortunes.add("You will see an interesting animal today.");
        listOfFortunes.add("You will step in a puddle today.");
        listOfFortunes.add("You will win the lottery today.");
        listOfFortunes.add("You will eat something surprisingly delicious today.");

        JTextArea textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(333, 333));
        textArea.setEditable(false);


        textArea.setFont(new Font("Monospaced", Font.BOLD, 24));
        middleContainer.add(scrollPane);
        mainContainer.add(middleContainer);
        middleContainer.setLayout(new BoxLayout(middleContainer, BoxLayout.Y_AXIS));

        // bottom panel
        JPanel bottomContainer = new JPanel();
        JButton read = new JButton("Read my fortune!");
        read.setFont(new Font("Dialog", Font.BOLD, 15));
        JButton quit = new JButton("Press to quit");
        JPanel buttonPanel = new JPanel();
        quit.setFont(new Font("Dialog", Font.BOLD, 15));

        // Action for the Read button
        AtomicInteger prevIdx = new AtomicInteger(-1);
        read.addActionListener(e -> {
            Random rand = new Random();
            int idx = rand.nextInt(listOfFortunes.size());
            if (idx != prevIdx.get()) {
                prevIdx.set(idx);
                textArea.append(listOfFortunes.get(idx) + "\n");
            }
        });

        quit.addActionListener(e -> System.exit(0));

        buttonPanel.add(read);
        buttonPanel.add(quit);

        bottomContainer.add(buttonPanel);
        mainContainer.add(bottomContainer);
        bottomContainer.setLayout(new BoxLayout(bottomContainer, BoxLayout.Y_AXIS));
        this.add(mainContainer);
    }
}
