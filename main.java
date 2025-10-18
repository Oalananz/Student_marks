import javax.swing.JFrame;

public class Main {
    public static void main(String[] args) {
        DataBase.connectToDatabase();
        ST frame=new ST();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setVisible(true);
    }
}
