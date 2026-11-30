package co2123.gamestudio.controller;

import co2123.gamestudio.GameStudioApplication;
import co2123.gamestudio.model.*;
import co2123.gamestudio.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
public class AddEditController {

    @Autowired private StudioRepository studioRepo;
    @Autowired private AwardRepository awardRepo;
    @Autowired private ScreenshotRepository screenshotRepo;
    @Autowired private ReviewRepository reviewRepo;
    @Autowired private GenreRepository genreRepo;

    //    updated
    @RequestMapping("editStudio")
    public String editStudioForm(@RequestParam("id") Integer id, Model model) {

        Optional<Studio> foundStudio = studioRepo.findById(id);
//        Studio foundStudio = findStudio(id);
        if (foundStudio.isEmpty()) {
            return "redirect:/admin";
        }
//        if(foundStudio == null) {
//            return "redirect:/admin";
//        }
        model.addAttribute("studio", foundStudio.get());
        return "forms/editStudio";
    }

//    updated
    @RequestMapping("editedStudio")
    public String submittedEditForm(@RequestParam("id") Integer id, @ModelAttribute Studio studio, Model model) {
        Optional<Studio> foundStudio = studioRepo.findById(id);
        if (foundStudio.isEmpty()) {
            return "redirect:/admin";
        }
//        Studio foundStudio = findStudio(id);
        Studio existingStudio = foundStudio.get();

        existingStudio.setName(studio.getName());
        existingStudio.setHeadquarters(studio.getHeadquarters());
        existingStudio.setSpecialism(studio.getSpecialism());
        studioRepo.save(existingStudio);
//        foundStudio.setName(foundStudio.get());
//        foundStudio.setHeadquarters(studio.getHeadquarters());
//        foundStudio.setSpecialism(studio.getSpecialism());

        model.addAttribute("studio", existingStudio);
        return "redirect:/studio?id=" + id;
    }

//    updated
    @RequestMapping("editStudioProfile")
    public String editStudioProfileForm(@RequestParam Integer id, Model model) {
        Optional<Studio> foundStudio = studioRepo.findById(id);
        if (foundStudio.isEmpty()) {
            return "redirect:/admin";
        }
//        Studio foundStudio = findStudio(id);
//        if (foundStudio == null) {
//            return "redirect:/admin";
//        }

        StudioProfile profile = foundStudio.get().getProfile();
//        StudioProfile profile = foundStudio.getProfile();

        if(profile == null){
            model.addAttribute("profile", new StudioProfile());
        } else {
            model.addAttribute("profile", profile);
        }
        model.addAttribute("studio", id);
        return "forms/editStudioProfile";
    }

//    updated
    @RequestMapping("editedStudioProfile")
    public String submittedProfileEditForm(@RequestParam Integer id, @ModelAttribute StudioProfile profile, Model model) {
        Optional<Studio> foundStudio = studioRepo.findById(id);
        if (foundStudio.isEmpty()) {
            return "redirect:/admin";
        }
//        Studio foundStudio = findStudio(id);
//        if (foundStudio == null) {
//            return "redirect:/admin";
//        }

        Studio existingStudio = foundStudio.get();
        StudioProfile existingProfile = existingStudio.getProfile();

        if(existingProfile == null){
//            profile.setId(GameStudioApplication.studioprofileList.size()+1);
            existingStudio.setProfile(profile);
//            GameStudioApplication.studioprofileList.add(profile);
        } else {
//            GameStudioApplication.studioprofileList.remove(foundStudio.getProfile());
//            GameStudioApplication.studioprofileList.add(profile);

            existingProfile.setBio(profile.getBio());
            existingProfile.setWebsite(profile.getWebsite());
            existingProfile.setSocialMediaHandle(profile.getSocialMediaHandle());
//            foundStudio.getProfile().setBio(profile.getBio());
//            foundStudio.getProfile().setSocialMediaHandle(profile.getSocialMediaHandle());
//            foundStudio.getProfile().setWebsite(profile.getWebsite());
        }

        model.addAttribute("studio", existingStudio);
        studioRepo.save(existingStudio);
        return "redirect:/studio?id=" + id;
    }

//    GAME
//    updated
    @RequestMapping("newGame")
    public String newGameForm(@RequestParam Integer id, Model model) {
        Optional<Studio> foundStudio = studioRepo.findById(id);
        if (foundStudio.isEmpty()) {
            return "redirect:/admin";
        }

        model.addAttribute("studio", foundStudio.get());
        model.addAttribute("game", new Game());
        model.addAttribute("genres", genreRepo.findAll());
        return "forms/newGame";
    }

//    updated
    @RequestMapping("addGame")
    public String addGame(@RequestParam Integer studioid, @RequestParam List<Integer> genreIds, @ModelAttribute Game game, Model model) {
        Optional<Studio> foundStudio = studioRepo.findById(studioid);
        if (foundStudio.isEmpty()) {
            return "redirect:/admin";
        }

        Studio existingStudio = foundStudio.get();
        game.setStudio(existingStudio);

        game.setGenres(new ArrayList<>());
        for(Integer genreId : genreIds){
            game.getGenres().add(genreRepo.findById(genreId).get());
        }

        game.setReviews(new ArrayList<>());
        existingStudio.getGames().add(game);
        studioRepo.save(existingStudio);

        model.addAttribute("studio", existingStudio);
        return "redirect:/studio?id=" + studioid;
    }

//    REVIEW
//    updated
    @RequestMapping("newReview")
    public String newReview(@RequestParam Integer studioid, @RequestParam Integer gameid, Model model) {
        Optional<Studio>  foundStudio = studioRepo.findById(studioid);
        if (foundStudio.isEmpty()) {
            return "redirect:/admin";
        }

        model.addAttribute("studio", foundStudio.get());
        model.addAttribute("gameid",gameid);
        model.addAttribute("review", new Review());
        return "forms/newReview";
    }

//    updated
    @RequestMapping("addReview")
    public String addReview(@RequestParam Integer studioid, @RequestParam Integer gameid, @ModelAttribute Review review, Model model) {
        Optional<Studio> foundStudio = studioRepo.findById(studioid);
        if (foundStudio.isEmpty()) {
            return "redirect:/admin";
        }

        Studio existingStudio = foundStudio.get();
        Game foundGame = null;
        for (Game game : existingStudio.getGames()) {
            if (game.getId() == gameid) {
                foundGame = game;
                break;
            }
        }

        if (foundGame == null) {
            return "redirect:/admin";
        }

        review.setReviewDate(LocalDateTime.now());
        review.setGame(foundGame);
//        review.setId(GameStudioApplication.reviewList.size()+1);
        reviewRepo.save(review);
//        GameStudioApplication.reviewList.add(review);

        model.addAttribute("studio", existingStudio);
        return "redirect:/studio?id=" + studioid;
    }

//    SCREENSHOT
//    updated
    @RequestMapping("newScreenshot")
    public String newScreenshot(@RequestParam Integer studioid, Model model) {
        Optional<Studio> foundStudio = studioRepo.findById(studioid);
        if (foundStudio.isEmpty()) {
            return "redirect:/admin";
        }
//        Studio foundStudio = findStudio(studioid);
//        if (foundStudio == null) {
//            return "redirect:/admin";
//        }

        model.addAttribute("studio", foundStudio.get());
        model.addAttribute("screenshot", new Screenshot());
        return "forms/newScreenshot";
    }

//    updated
    @RequestMapping("addScreenshot")
    public String addScreenshot(@RequestParam Integer studioid, @ModelAttribute Screenshot screenshot, Model model) {
        Optional<Studio> foundStudio = studioRepo.findById(studioid);
        if (foundStudio.isEmpty()) {
            return "redirect:/admin";
        }
//        Studio foundStudio = findStudio(studioid);
//        if (foundStudio == null) {
//            return "redirect:/admin";
//        }

        Studio existingStudio = foundStudio.get();
        screenshot.setStudio(existingStudio);
        screenshotRepo.save(screenshot);
//        screenshot.setId(GameStudioApplication.screenshotList.size()+1);
//        GameStudioApplication.screenshotList.add(screenshot);


//        if(existingStudio.getScreenshots() == null || existingStudio.getScreenshots().isEmpty()){
//            existingStudio.setScreenshots(new ArrayList<>());
//        }
//        existingStudio.getScreenshots().add(screenshot);

        model.addAttribute("studio", existingStudio);
        return "redirect:/studio?id=" + studioid;
    }

//    AWARD
//    updated
    @RequestMapping("newAward")
    public String newAward(@RequestParam Integer studioid, Model model) {
        Optional<Studio> foundStudio = studioRepo.findById(studioid);
        if (foundStudio.isEmpty()) {
            return "redirect:/admin";
        }
//        Studio foundStudio = findStudio(studioid);
//        if (foundStudio == null) {
//            return "redirect:/admin";
//        }

        model.addAttribute("studio", foundStudio.get());
        model.addAttribute("award", new Award());
        return "forms/newAward";
    }

//    updated
    @RequestMapping("addAward")
    public String addAward(@RequestParam Integer studioid, @ModelAttribute Award award, Model model) {
        Optional<Studio> foundStudio = studioRepo.findById(studioid);
        if (foundStudio.isEmpty()) {
            return "redirect:/admin";
        }
//        Studio foundStudio = findStudio(studioid);
//        if (foundStudio == null) {
//            return "redirect:/admin";
//        }

//        award.setStudio(foundStudio);
        Studio existingStudio = foundStudio.get();
        award.setStudio(existingStudio);
//        award.setId(GameStudioApplication.awardList.size()+1);
        awardRepo.save(award);
//        GameStudioApplication.awardList.add(award);

//        if(existingStudio.getAwards() == null || existingStudio.getAwards().isEmpty()){
//            existingStudio.setAwards(new ArrayList<>());
//        }
//        existingStudio.getAwards().add(award);

        model.addAttribute("studio", existingStudio);
        return "redirect:/studio?id=" + studioid;
    }

//    GAME
//    updated
    @RequestMapping("editGame")
    public String editGameForm(@RequestParam Integer studioid, @RequestParam Integer gameid, Model model) {
        Optional<Studio> foundStudio = studioRepo.findById(studioid);
        if (foundStudio.isEmpty()) {
            return "redirect:/admin";
        }
        Studio existingStudio = foundStudio.get();

        Game foundGame = null;
        for (Game game : existingStudio.getGames()) {
            if (game.getId() == gameid) {
                foundGame = game;
                break;
            }
        }

        if (foundGame == null) {
            return "redirect:/admin";
        }

        model.addAttribute("studio", existingStudio);
        model.addAttribute("game", foundGame);
        model.addAttribute("genres", genreRepo.findAll());
        return "forms/editGame";
    }

    @RequestMapping("editedGame")
    public String submittedEditGameForm(@RequestParam Integer studioid, @RequestParam Integer gameid, @RequestParam(required = false) List<Integer> genreIds, @ModelAttribute Game game, Model model) {
        Optional<Studio> foundStudio = studioRepo.findById(studioid);
        if (foundStudio.isEmpty()) {
            return "redirect:/admin";
        }
        Studio existingStudio = foundStudio.get();

        Game foundGame = null;
        for (Game d : existingStudio.getGames()) {
            if (d.getId() == gameid) {
                foundGame = d;
                break;
            }
        }

        if (foundGame == null) {
            return "redirect:/admin";
        }

        foundGame.setTitle(game.getTitle());
        foundGame.setPrice(game.getPrice());
        foundGame.setDescription(game.getDescription());
        foundGame.setDifficultyLevel(game.getDifficultyLevel());

        if(foundGame.getGenres() == null){
            foundGame.setGenres(new ArrayList<>());
        } else {
            foundGame.getGenres().clear();
        }

        if (genreIds != null) {
            for(Integer genreId : genreIds){
                foundGame.getGenres().add(genreRepo.findById(genreId).get());
            }
        }


        studioRepo.save(existingStudio);
        model.addAttribute("studio", existingStudio);
        return "redirect:/studio?id=" + studioid;
    }

    //    REVIEW
//    updated
    @RequestMapping("editReview")
    public String editReview(@RequestParam Integer studioId, @RequestParam Integer reviewId, Model model) {
        Optional<Studio> foundStudio = studioRepo.findById(studioId);
        if (foundStudio.isEmpty()) {
            return "redirect:/admin";
        }

        Optional<Review> foundReview = reviewRepo.findById(reviewId);
        if (foundReview.isEmpty()) {
            return "redirect:/admin";
        }

        model.addAttribute("studio", foundStudio.get());
        model.addAttribute("review", foundReview.get());
        return "forms/editReview";
    }

//    updated
    @RequestMapping("editedReview")
    public String editedReview(@RequestParam Integer studioId, @RequestParam Integer reviewId, @ModelAttribute Review review, Model model) {
        Optional<Review> foundReview = reviewRepo.findById(reviewId);
        if (foundReview.isEmpty()) {
            return "redirect:/admin";
        }
//        Review foundReview = null;
//        for(Review r : GameStudioApplication.reviewList){
//            if(r.getId() == reviewId){
//                foundReview = r;
//            }
//        }
//
//        if (foundReview == null) {
//            return "redirect:/admin";
//        }
        Review existingReview = foundReview.get();

        existingReview.setReviewerName(review.getReviewerName());
        existingReview.setComment(review.getComment());
        existingReview.setRating(review.getRating());
        reviewRepo.save(existingReview);

        Optional<Studio> foundStudio = studioRepo.findById(studioId);
        if (foundStudio.isEmpty()) {
            return "redirect:/admin";
        }
//        Studio foundStudio = findStudio(studioId);
//        if (foundStudio == null) {
//            return "redirect:/admin";
//        }

        model.addAttribute("studio", foundStudio.get());
        return "redirect:/studio?id=" + studioId;
    }

    //    SCREENSHOT
//    updated
    @RequestMapping("editScreenshot")
    public String editScreenshot(@RequestParam Integer screenshotId, Model model) {
        Optional<Screenshot> foundScreenshot = screenshotRepo.findById(screenshotId);
        if (foundScreenshot.isEmpty()) {
            return "redirect:/admin";
        }
//        Screenshot foundScreenshot = null;
//        for(Screenshot p : GameStudioApplication.screenshotList){
//            if(p.getId() == screenshotId){
//                foundScreenshot = p;
//            }
//        }
//
//        if (foundScreenshot == null) {
//            return "redirect:/admin";
//        }

        model.addAttribute("screenshot", foundScreenshot.get());
        return "forms/editScreenshot";
    }

//    updated
    @RequestMapping("editedScreenshot")
    public String editedScreenshot(@RequestParam Integer screenshotId, @ModelAttribute Screenshot screenshot, Model model) {
        Optional<Screenshot> foundScreenshot = screenshotRepo.findById(screenshotId);
        if (foundScreenshot.isEmpty()) {
            return "redirect:/admin";
        }
//        Screenshot foundScreenshot = null;
//        for(Screenshot p : GameStudioApplication.screenshotList){
//            if(p.getId() == screenshotId){
//                foundScreenshot = p;
//            }
//        }
//
//        if (foundScreenshot == null) {
//            return "redirect:/admin";
//        }
        Screenshot existingScreenshot = foundScreenshot.get();
        existingScreenshot.setDescription(screenshot.getDescription());
        existingScreenshot.setImageUrl(screenshot.getImageUrl());
        screenshotRepo.save(existingScreenshot);

        Studio foundStudio = existingScreenshot.getStudio();
        if (foundStudio == null) {
            return "redirect:/admin";
        }

//        model.addAttribute("studio", foundStudio);
        return "redirect:/studio?id=" + foundStudio.getId();
    }

//    AWARD
//    updated
    @RequestMapping("editAward")
    public String editAward(@RequestParam Integer awardId, Model model) {
        Optional<Award> foundAward = awardRepo.findById(awardId);
        if (foundAward.isEmpty()) {
            return "redirect:/admin";
        }
//        Award foundAward = null;
//        for(Award a : GameStudioApplication.awardList){
//            if(a.getId() == awardId){
//                foundAward = a;
//            }
//        }
//
//        if (foundAward == null) {
//            return "redirect:/admin";
//        }

        model.addAttribute("award", foundAward.get());
        return "forms/editAward";
    }

//    updated
    @RequestMapping("editedAward")
    public String editedAward(@RequestParam Integer awardId, @ModelAttribute Award award, Model model) {
        Optional<Award> foundAward = awardRepo.findById(awardId);
        if (foundAward.isEmpty()) {
            return "redirect:/admin";
        }
//        Award foundAward = null;
//        for(Award a : GameStudioApplication.awardList){
//            if(a.getId() == awardId){
//                foundAward = a;
//            }
//        }

//        if (foundAward == null) {
//            return "redirect:/admin";
//        }
        Award existingAward = foundAward.get();

        existingAward.setTitle(award.getTitle());
        existingAward.setYear(award.getYear());

        awardRepo.save(existingAward);
        Studio foundStudio = existingAward.getStudio();
        if (foundStudio == null) {
            return "redirect:/admin";
        }

//        model.addAttribute("studio", foundStudio);
        return "redirect:/studio?id=" + foundStudio.getId();
    }

}
