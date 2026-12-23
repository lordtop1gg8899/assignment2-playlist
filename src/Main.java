public class Main {
    public static void main(String[] args) {
        Artist artist1 = new Artist("Aru Nova", "pop", 2018);
        Artist artist2 = new Artist("Sora Lind", "rock", 2016);

        Song song1 = new Song("Yerassyl Kunarbekov", artist1, 205);
        Song song2 = new Song("Midnight Echo", artist1, 185);
        Song song3 = new Song("Steppe Wind", artist2, 240);
        Song song4 = new Song("Iron Sky", artist2, 198);

        Artist invalidArtist = new Artist("   ", null, 1850);
        Song invalidSong = new Song("", null, -15);
        System.out.println("Invalid artist: " + invalidArtist);
        System.out.println("Invalid song: " + invalidSong);

        Playlist morningMix = new Playlist("Morning Mix", 5);
        morningMix.add(song1);
        morningMix.add(song2);
        morningMix.add(song3);

        Playlist studyVibe = new Playlist("Study Vibe", 5);
        studyVibe.add(song2);
        studyVibe.add(song4);

        morningMix.playAll();
        morningMix.playAll();
        morningMix.playAll();
        studyVibe.playAll();

        song1.like();
        song1.like();
        song2.like();
        song3.like();
        song4.like();

        System.out.println();
        morningMix.printReport();
        System.out.println();
        studyVibe.printReport();

        System.out.println();
        System.out.println("Shared song same object: " + (morningMix.get(1) == studyVibe.get(0)));
        System.out.println("Plays in Morning Mix: " + morningMix.get(1).getPlays());
        System.out.println("Plays in Study Vibe: " + studyVibe.get(0).getPlays());

        System.out.println();
        System.out.println("Most played in Morning Mix: " + morningMix.mostPlayed());
        morningMix.moveUp(2);
        Song removed = morningMix.remove(0);
        System.out.println("Removed: " + removed);
        morningMix.printReport();

        System.out.println();
        Song[] copy = morningMix.getSongs();
        copy[0] = null;
        System.out.println("Copy[0]: " + copy[0]);
        System.out.println("Playlist get(0): " + morningMix.get(0));
    }
}
