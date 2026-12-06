//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Program[] pr = new Program[] {new Tool("Calculator", 100), new Tool("Notepad", 50), new Game("Tetris", 67), new Game("Sudoku", 43), new OnlineGame("Minecraft", 14000), new OnlineGame("Fortnite", 64000) };

        for (int i = 0; i < pr.length; i++) {
            pr[i].install();
            pr[i].run();
            System.out.println();
        }

        System.out.println();
        for (int i = 0; i < pr.length; i++) {
            if (pr[i] instanceof Game) ((Game) pr[i]).play();
        }

    }
}