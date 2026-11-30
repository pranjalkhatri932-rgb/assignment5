


In Phase 1, I created a `Guardian` class with two public fields: `name` and `defenseRating`. I created two Guardian objects in my main method and directly changed their field values.

In a larger game, allowing outside code to directly change a Guardian's defense rating could cause cheating. For example, a player could change their defense rating to an extremely high number to become almost impossible to defeat.

Direct field access limits my control as a developer because any part of the program can change the fields without following rules or validation. This could lead to bugs or unfair gameplay.
