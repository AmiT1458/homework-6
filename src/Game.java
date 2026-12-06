public class Game extends Program {

    public Game(String name, int size) {
        super(name, size);
    }

    private enum Genre {
        ACTION, STRATEGY, SPORTS, PUZZLE, ADVENTURE
    }



    public void play() {
        System.out.println("Playing " + super.getName());
    }

    @Override
    public void run() {
        super.run();
        play();
    }


}
