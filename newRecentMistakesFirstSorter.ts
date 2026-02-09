class newRecentMistakesFirstSorter {

    organize(cards: any[]): any[] {

        let wrong: any[] = [];
        let right: any[] = [];

        for (let c of cards) {
            if (c.wasAnsweredCorrectlyLastTime() === false) {
                wrong.push(c);
            } else {
                right.push(c);
            }
        }

        if (wrong.length === 0) {
            return cards;
        }

        return wrong.concat(right);
    }
}

//Test

let cards = [
    { id: "A", wasAnsweredCorrectlyLastTime: () => true },
    { id: "B", wasAnsweredCorrectlyLastTime: () => false },
    { id: "C", wasAnsweredCorrectlyLastTime: () => true },
    { id: "D", wasAnsweredCorrectlyLastTime: () => false }
];

let sorter = new newRecentMistakesFirstSorter();

console.log("Before:");
console.log(cards);

console.log("After:");
console.log(sorter.organize(cards));
