public class OnlineGame extends Game{

    public OnlineGame(String name, int size) {
        super(name, size);
    }

    public void connect() {
        System.out.println("Connecting " + super.getName() + " to server");
    }

    @Override
    public void play() {
        connect();
        super.play();
    }
}
