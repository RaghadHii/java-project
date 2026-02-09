public class Card {

    private String name;
    private boolean answeredCorrectlyLastTime;

    public Card(String name, boolean answeredCorrectlyLastTime) {
        this.name = name;
        this.answeredCorrectlyLastTime = answeredCorrectlyLastTime;
    }

    public boolean wasAnsweredCorrectlyLastTime() {
        return answeredCorrectlyLastTime;
    }

    @Override
    public String toString() {
        return name;
    }
}

