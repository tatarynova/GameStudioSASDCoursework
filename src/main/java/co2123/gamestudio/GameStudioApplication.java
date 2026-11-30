package co2123.gamestudio;

import co2123.gamestudio.model.*;
import co2123.gamestudio.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class GameStudioApplication implements CommandLineRunner {

//    AWARDS updated
    @Autowired private AwardRepository awardRepo;
//    SCREENSHOT updated
    @Autowired private ScreenshotRepository screenshotRepo;
//    REVIEW updated
    @Autowired private ReviewRepository reviewRepo;
//    GENRE updated
    @Autowired private GenreRepository genreRepo;
//    STUDIO AND STUDIO PROFILE updated
    @Autowired private StudioRepository studioRepo;


    public static void main(String[] args) {
        SpringApplication.run(GameStudioApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        //Creating 1 StudioProfile
        StudioProfile profile = new StudioProfile();
        profile.setBio("An independent studio creating imaginative puzzle and strategy games.");
        profile.setSocialMediaHandle("@pixelforgegames");
        profile.setWebsite("http://pixelforge.fakewebsite.com");

        //Creating 1 Studio
        Studio studio = new Studio();
        studio.setName("Pixel Forge");
        studio.setHeadquarters("London");
        studio.setSpecialism("Puzzle and Strategy Games");
        studio.setProfile(profile);

        //Creating 2 Genres
        Genre strategy = new Genre();
        strategy.setName("Strategy");

        Genre adventure = new Genre();
        adventure.setName("Adventure");

        genreRepo.save(strategy);
        genreRepo.save(adventure);

        //Creating 2 Games then saving the studio with games
        Game sillyChess = new Game();
        sillyChess.setTitle("Silly Chess");
        sillyChess.setDescription("A light-hearted strategy game in which chess pieces wear silly little hats.");
        sillyChess.setDifficultyLevel(5);
        sillyChess.setPrice(8.99);
        sillyChess.setGenres(new ArrayList<>());
        sillyChess.getGenres().add(strategy);
        sillyChess.setStudio(studio);

        Game funkyAdventure = new Game();
        funkyAdventure.setTitle("Dr. Funky's Adventure");
        funkyAdventure.setDescription("A colourful adventure through mysterious worlds filled with puzzles.");
        funkyAdventure.setDifficultyLevel(2);
        funkyAdventure.setPrice(6.55);
        funkyAdventure.setGenres(new ArrayList<>());
        funkyAdventure.getGenres().add(adventure);
        funkyAdventure.setStudio(studio);

        studio.setGames(new ArrayList<>());
        studio.getGames().add(sillyChess);
        studio.getGames().add(funkyAdventure);
        studioRepo.save(studio);

        //Creating 2 Reviews
        Review review1 = new Review();
        review1.setReviewerName("Sofia");
        review1.setRating(5);
        review1.setComment("Funny and surprisingly challenging!");
        review1.setReviewDate(LocalDateTime.now());
        review1.setGame(sillyChess);

        Review review2 = new Review();
        review2.setReviewerName("Jamie");
        review2.setRating(4);
        review2.setComment("What even is this game?!");
        review2.setReviewDate(LocalDateTime.now());
        review2.setGame(funkyAdventure);

        reviewRepo.save(review1);
        reviewRepo.save(review2);

        // Creating 2 Screenshots
        Screenshot sillyChessScreenshot = new Screenshot();
        sillyChessScreenshot.setImageUrl("silly-chess.jpg");
        sillyChessScreenshot.setDescription("A chess board.");
        sillyChessScreenshot.setStudio(studio);

        Screenshot funkyAdventureScreenshot = new Screenshot();

        funkyAdventureScreenshot.setImageUrl("funky-adventure.jpg");
        funkyAdventureScreenshot.setDescription("Dr. Funky poses.");
        funkyAdventureScreenshot.setStudio(studio);

        screenshotRepo.save(sillyChessScreenshot);

        screenshotRepo.save(funkyAdventureScreenshot);

        //Creating 2 Awards
        Award award1 = new Award();
        award1.setTitle("Best Independent Strategy Game");
        award1.setYear(2025);
        award1.setStudio(studio);

        Award award2 = new Award();
        award2.setTitle("Players' Choice Award");
        award2.setYear(2024);
        award2.setStudio(studio);

        awardRepo.save(award1);
        awardRepo.save(award2);


        //Creating another studio to populate the database
        StudioProfile profile2 = new StudioProfile();
        profile2.setBio("A Leicester-based studio creating accessible games inspired by local stories.");
        profile2.setSocialMediaHandle("@foxglovegames");
        profile2.setWebsite("http://foxglovegames.fakewebsite.com");

        Studio studio2 = new Studio();
        studio2.setName("Foxglove Games");
        studio2.setHeadquarters("Leicester");
        studio2.setSpecialism("Simulation and Educational Games");
        studio2.setProfile(profile2);

        //Creating 2 more Genres
        Genre simulation = new Genre();
        simulation.setName("Simulation");

        Genre educational = new Genre();
        educational.setName("Educational");

        genreRepo.save(simulation);
        genreRepo.save(educational);

        //Creating 3 Games
        Game marketManager = new Game();
        marketManager.setTitle("Leicester Market Manager");
        marketManager.setDescription("Build and manage a busy market while supporting independent traders.");
        marketManager.setDifficultyLevel(3);
        marketManager.setPrice(4.99);
        marketManager.setGenres(new ArrayList<>());
        marketManager.getGenres().add(simulation);
        marketManager.getGenres().add(educational);
        marketManager.setStudio(studio2);

        Game magicGarden = new Game();
        magicGarden.setTitle("Magic Garden");
        magicGarden.setDescription("Grow unusual plants and manage resources in a magical garden.");
        magicGarden.setDifficultyLevel(1);
        magicGarden.setPrice(2.99);
        magicGarden.setGenres(new ArrayList<>());
        magicGarden.getGenres().add(simulation);
        magicGarden.setStudio(studio2);

        Game codeQuest = new Game();
        codeQuest.setTitle("Code Quest");
        codeQuest.setDescription("Solve programming puzzles to guide a robot through a digital world.");
        codeQuest.setDifficultyLevel(1);
        codeQuest.setPrice(3.75);
        codeQuest.setGenres(new ArrayList<>());
        codeQuest.getGenres().add(educational);
        codeQuest.setStudio(studio2);

        studio2.setGames(new ArrayList<>());
        studio2.getGames().add(marketManager);
        studio2.getGames().add(magicGarden);
        studio2.getGames().add(codeQuest);
        studioRepo.save(studio2);

        //Creating 3 Reviews
        Review review3 = new Review();
        review3.setReviewerName("Tom");
        review3.setRating(5);
        review3.setComment("An entertaining way to learn about running a market!");
        review3.setReviewDate(LocalDateTime.now());
        review3.setGame(marketManager);

        Review review4 = new Review();
        review4.setReviewerName("Ayesha");
        review4.setRating(4);
        review4.setComment("The different plants make every magic garden unique.");
        review4.setReviewDate(LocalDateTime.now());
        review4.setGame(magicGarden);

        Review review5 = new Review();
        review5.setReviewerName("Pierre");
        review5.setRating(5);
        review5.setComment("The programming puzzles were challenging and enjoyable!");
        review5.setReviewDate(LocalDateTime.now());
        review5.setGame(codeQuest);

        reviewRepo.save(review3);
        reviewRepo.save(review4);
        reviewRepo.save(review5);

        //Creating 3 Screenshots
        Screenshot marketScreenshot = new Screenshot();
        marketScreenshot.setImageUrl("market-manager.jpg");
        marketScreenshot.setDescription("A busy market.");
        marketScreenshot.setStudio(studio2);

        Screenshot gardenScreenshot = new Screenshot();
        gardenScreenshot.setImageUrl("magic-garden.jpg");
        gardenScreenshot.setDescription("A magic garden.");
        gardenScreenshot.setStudio(studio2);

        Screenshot codeQuestScreenshot = new Screenshot();
        codeQuestScreenshot.setImageUrl("code-quest.jpg");
        codeQuestScreenshot.setDescription("Image of code and a cute plush toy.");
        codeQuestScreenshot.setStudio(studio2);

        screenshotRepo.save(marketScreenshot);
        screenshotRepo.save(gardenScreenshot);
        screenshotRepo.save(codeQuestScreenshot);

        //Creating an Award
        Award award3 = new Award();
        award3.setTitle("Leicester Independent Game Award");
        award3.setYear(2026);
        award3.setStudio(studio2);

        awardRepo.save(award3);


        //Creating another Studio
        StudioProfile profile3 = new StudioProfile();
        profile3.setBio("Creating atmospheric games based on exploration, mystery, and storytelling.");
        profile3.setSocialMediaHandle("@moonbeaminteractive");
        profile3.setWebsite("http://moonbeaminteractive.fakewebsite.com");

        Studio studio3 = new Studio();
        studio3.setName("Moonbeam Interactive");
        studio3.setHeadquarters("Manchester");
        studio3.setSpecialism("Narrative Adventure Games");
        studio3.setProfile(profile3);

        //Creating 2 more Genres
        Genre puzzle = new Genre();
        puzzle.setName("Puzzle");

        Genre narrative = new Genre();
        narrative.setName("Narrative");

        genreRepo.save(puzzle);
        genreRepo.save(narrative);

        //Creating 3 Games
        Game clockworkMaze = new Game();
        clockworkMaze.setTitle("Clockwork Maze");
        clockworkMaze.setDescription("Explore a mechanical labyrinth filled with moving rooms and intricate puzzles.");
        clockworkMaze.setDifficultyLevel(4);
        clockworkMaze.setPrice(3.15);
        clockworkMaze.setGenres(new ArrayList<>());
        clockworkMaze.getGenres().add(puzzle);
        clockworkMaze.getGenres().add(narrative);
        clockworkMaze.setStudio(studio3);

        Game motoBear = new Game();
        motoBear.setTitle("MotoBear");
        motoBear.setDescription(
                "Investigate crimes with a part bear part motorbike."
        );
        motoBear.setDifficultyLevel(3);
        motoBear.setPrice(3.85);
        motoBear.setGenres(new ArrayList<>());
        motoBear.getGenres().add(narrative);
        motoBear.setStudio(studio3);

        Game lanternLibrary = new Game();
        lanternLibrary.setTitle("The Lantern Library");
        lanternLibrary.setDescription("Solve literary puzzles inside a magical library that changes each night.");
        lanternLibrary.setDifficultyLevel(2);
        lanternLibrary.setPrice(1.45);
        lanternLibrary.setGenres(new ArrayList<>());
        lanternLibrary.getGenres().add(puzzle);
        lanternLibrary.setStudio(studio3);

        studio3.setGames(new ArrayList<>());
        studio3.getGames().add(clockworkMaze);
        studio3.getGames().add(motoBear);
        studio3.getGames().add(lanternLibrary);

        studioRepo.save(studio3);

        //Creating 3 Reviews
        Review review6 = new Review();
        review6.setReviewerName("Lucie");
        review6.setRating(5);
        review6.setComment("The clockwork puzzles were clever!");
        review6.setReviewDate(LocalDateTime.now());
        review6.setGame(clockworkMaze);

        Review review7 = new Review();
        review7.setReviewerName("Priya");
        review7.setRating(4);
        review7.setComment("I wish I was part motorbike.");
        review7.setReviewDate(LocalDateTime.now());
        review7.setGame(motoBear);

        Review review8 = new Review();
        review8.setReviewerName("Harriet");
        review8.setRating(3);
        review8.setComment("The story was interesting but some puzzles were difficult.");
        review8.setReviewDate(LocalDateTime.now());
        review8.setGame(motoBear);

        reviewRepo.save(review6);
        reviewRepo.save(review7);
        reviewRepo.save(review8);

        //Creating 2 Screenshots
        Screenshot clockworkScreenshot = new Screenshot();
        clockworkScreenshot.setImageUrl("clockwork-maze.jpg");
        clockworkScreenshot.setDescription("Clocks and interlocking gears.");
        clockworkScreenshot.setStudio(studio3);

        Screenshot motobearScreenshot = new Screenshot();
        motobearScreenshot.setImageUrl("motobear.jpg");
        motobearScreenshot.setDescription("Teddy bear in a car.");
        motobearScreenshot.setStudio(studio3);

        screenshotRepo.save(clockworkScreenshot);
        screenshotRepo.save(motobearScreenshot);

        //Creating an Award
        Award award4 = new Award();

        award4.setTitle("Best Narrative Adventure");
        award4.setYear(2026);
        award4.setStudio(studio3);
        awardRepo.save(award4);
    }
}
