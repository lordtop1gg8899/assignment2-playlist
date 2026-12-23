Assignment 2 Playlist

1. What the Program Does
This Java program builds the core of a simple music app using three classes: `Artist`, `Song`, and `Playlist`. An `Artist` cannot be changed after creation, while a `Song` belongs to one artist and counts its plays and likes with safe default values for bad input. A `Playlist` stores songs in order inside a fixed-size array, blocks duplicate song references, and supports playing all songs, reordering, removing, and finding the most played song. The same `Song` object can be placed in multiple playlists at once, and `LabTests` checks normal, boundary, invalid, and copy cases.

[UML Class Diagram](docs/classes.png)

2. How to Compile and Run
Run from the project root folder:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

Screenshots
Main output:
![Main output](docs/screenshots/main.png)

LabTests output:
![LabTests output](docs/screenshots/tests.png)

3. Questions and Bug Fix

Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?

`Artist` cannot be changed after creation because all of its fields are `private final` and it has no setters, so returning it directly is safe. In `Playlist`, `final` only locks the array variable not the elements inside it returning the original array would let outside code change slots (for example, put `null` there) and break the playlist. Returning a new array of length `count` protects the playlist.

Why is the link between `Playlist` and `Song` an aggregation?

A `Song` is created outside a `Playlist` and can live without any playlist. The same `Song` object can also be shared by several playlists at the same time, and removing it from a playlist does not destroy the song itself.

One bug I met and how I fixed it

In the first version of `LabTests.java` the tie test for `mostPlayed()` did not actually create a tie because `s1` had more plays than `s2` and `s3` I added an extra `s2.play()` call so `s1` and `s2` had the same number of plays, and now the test really checks that the first song wins on a tie.

4. AI Use
Tool: Gemini
Purpose: Assistance with troubleshooting GitHub and IntelliJ IDEA issues, formatting consultations, and finding learning resources.
