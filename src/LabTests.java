public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + name);
        } else {
            failed++;
            System.out.println("[FAIL] " + name);
        }
    }

    public static void main(String[] args) {
        Artist a1 = new Artist("Aru Nova", "pop", 2018);
        check("Normal: Artist valid fields, isActiveIn, toString",
                a1.getName().equals("Aru Nova")
                        && a1.getGenre().equals("pop")
                        && a1.getDebutYear() == 2018
                        && a1.isActiveIn(2025)
                        && !a1.isActiveIn(2017)
                        && a1.toString().equals("Aru Nova (pop, since 2018)"));

        Song s1 = new Song("Track One", a1, 185);
        s1.play();
        s1.play();
        boolean s1Liked = s1.like();
        check("Normal: Song play, like, likeRate, duration",
                s1.getTitle().equals("Track One")
                        && s1.getArtist() == a1
                        && s1.getSeconds() == 185
                        && s1.getPlays() == 2
                        && s1Liked
                        && s1.getLikes() == 1
                        && Math.abs(s1.likeRate() - 0.5) < 1e-9
                        && s1.duration().equals("3:05"));

        Song s2 = new Song("Track Two", a1, 200);
        Song s3 = new Song("Track Three", a1, 120);
        Playlist pl = new Playlist("Mix", 4);
        boolean added = pl.add(s1) && pl.add(s2) && pl.add(s3);
        boolean dupRejected = !pl.add(s2);
        pl.playAll();
        check("Normal: Playlist add, duplicate check, totalSeconds, toString, playAll",
                added
                        && dupRejected
                        && pl.getCount() == 3
                        && pl.get(0) == s1
                        && pl.totalSeconds() == 505
                        && pl.toString().equals("Mix (3/4, 8:25)")
                        && s1.getPlays() == 3
                        && s2.getPlays() == 1
                        && s3.getPlays() == 1);

        s2.play();
        s2.play();
        boolean moved = pl.moveUp(2);
        boolean moveOrderOk = moved && pl.get(1) == s3 && pl.get(2) == s2;
        Song tiedWinner = pl.mostPlayed();
        Song removed = pl.remove(0);
        check("Normal: Playlist moveUp, mostPlayed tie, remove shift",
                moveOrderOk
                        && tiedWinner == s1
                        && removed == s1
                        && pl.getCount() == 2
                        && pl.get(0) == s3
                        && pl.get(1) == s2);

        Artist minYear = new Artist("Old", "jazz", 1900);
        Artist maxYear = new Artist("New", "pop", 2026);
        Artist tooEarly = new Artist("Early", "folk", 1899);
        Artist tooLate = new Artist("Late", "pop", 2027);
        check("Boundary: Artist debutYear 1900 and 2026 kept, 1899 and 2027 become 0",
                minYear.getDebutYear() == 1900
                        && minYear.isActiveIn(1900)
                        && maxYear.getDebutYear() == 2026
                        && maxYear.isActiveIn(2026)
                        && tooEarly.getDebutYear() == 0
                        && tooLate.getDebutYear() == 0);

        Song minSong = new Song("Short", a1, 1);
        Song maxSong = new Song("Hour", a1, 3600);
        Song overMax = new Song("TooLong", a1, 3601);
        check("Boundary: Song seconds 1 and 3600 kept, 3601 becomes 0",
                minSong.getSeconds() == 1
                        && minSong.duration().equals("0:01")
                        && maxSong.getSeconds() == 3600
                        && maxSong.duration().equals("60:00")
                        && overMax.getSeconds() == 0
                        && overMax.duration().equals("-:--"));

        Song likeTest = new Song("Likes", a1, 100);
        boolean likeAtZero = likeTest.like();
        likeTest.play();
        boolean firstValidLike = likeTest.like();
        boolean secondBlockedLike = likeTest.like();
        check("Boundary: Song like cannot exceed plays",
                !likeAtZero
                        && firstValidLike
                        && !secondBlockedLike
                        && likeTest.getPlays() == 1
                        && likeTest.getLikes() == 1);

        Playlist tiny = new Playlist("Tiny", 0);
        Playlist huge = new Playlist("Huge", 150);
        check("Boundary: Playlist capacity 1..100, full add false, moveUp bounds",
                tiny.getCapacity() == 1
                        && huge.getCapacity() == 100
                        && tiny.add(minSong)
                        && !tiny.add(maxSong)
                        && !pl.moveUp(0)
                        && !pl.moveUp(pl.getCount()));

        Artist badArtist = new Artist("   ", "", -5);
        check("Invalid: Artist blank name, blank genre, negative year",
                badArtist.getName().equals("Unknown artist")
                        && badArtist.getGenre().equals("other")
                        && badArtist.getDebutYear() == 0
                        && !badArtist.isActiveIn(2020)
                        && badArtist.toString().equals("Unknown artist (other)"));

        Song badSong = new Song(null, null, 0);
        check("Invalid: Song null title, null artist, 0 seconds, zero-play likeRate",
                badSong.getTitle().equals("Untitled")
                        && badSong.getArtist().getName().equals("Unknown artist")
                        && badSong.getArtist().getGenre().equals("other")
                        && badSong.getSeconds() == 0
                        && badSong.duration().equals("-:--")
                        && badSong.likeRate() == 0.0);

        Playlist badPl = new Playlist("   ", 3);
        check("Invalid: Playlist blank name, add null, bad index, empty mostPlayed",
                badPl.getName().equals("New playlist")
                        && !badPl.add(null)
                        && badPl.get(-1) == null
                        && badPl.get(0) == null
                        && badPl.remove(0) == null
                        && badPl.remove(-2) == null
                        && badPl.mostPlayed() == null);

        Song[] copy = pl.getSongs();
        Song originalFirst = pl.get(0);
        copy[0] = badSong;
        check("Copy: getSongs returns independent copy",
                copy.length == pl.getCount()
                        && pl.get(0) == originalFirst
                        && pl.getSongs() != copy);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}
