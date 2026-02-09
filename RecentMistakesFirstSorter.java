import java.util.ArrayList;
import java.util.List;

public class RecentMistakesFirstSorter implements CardOrganizer {

    public List<Card> organize(List<Card> cards) {

        List<Card> wrong = new ArrayList<>();
        List<Card> right = new ArrayList<>();

        for (Card c : cards) {
            if (!c.wasAnsweredCorrectlyLastTime()) {
                wrong.add(c);
            } else {
                right.add(c);
            }
        }

        if (wrong.size() == 0) {
            return cards;
        }

        List<Card> result = new ArrayList<>();
        result.addAll(wrong);
        result.addAll(right);

        return result;
    }

    //Test
    public static void main(String[] args) {

        List<Card> cards = new ArrayList<>();

        cards.add(new Card("A", true));
        cards.add(new Card("B", false));
        cards.add(new Card("C", true));
        cards.add(new Card("D", false));

        System.out.println("Before:");
        System.out.println(cards);

        RecentMistakesFirstSorter sorter = new RecentMistakesFirstSorter();
        List<Card> result = sorter.organize(cards);

        System.out.println("After:");
        System.out.println(result);
    }
}

