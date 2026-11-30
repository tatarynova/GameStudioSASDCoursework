package co2123.gamestudio.controller;

import co2123.gamestudio.GameStudioApplication;
import co2123.gamestudio.model.*;
import co2123.gamestudio.repository.AwardRepository;
import co2123.gamestudio.repository.ReviewRepository;
import co2123.gamestudio.repository.ScreenshotRepository;
import co2123.gamestudio.repository.StudioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Controller
public class DeleteController {
    @Autowired private StudioRepository studioRepo;
    @Autowired private AwardRepository awardRepo;
    @Autowired private ReviewRepository reviewRepo;
    @Autowired private ScreenshotRepository screenshotRepo;

    @RequestMapping("/deleteStudio")
    public String deleteStudio(@RequestParam("id") Integer id) {

        Optional<Studio> foundStudio = studioRepo.findById(id);
        if(foundStudio.isPresent()){
            studioRepo.delete(foundStudio.get());
        }
        return "redirect:/admin";
    }

    @RequestMapping("/deleteGame")
    public String deleteGame(@RequestParam Integer studioid, @RequestParam Integer gameid) {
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

        existingStudio.getGames().remove(foundGame);
        studioRepo.save(existingStudio);

        return "redirect:/studio?id=" + studioid;
    }

    @RequestMapping("/deleteReview")
    public String deleteReview(@RequestParam Integer studioId, @RequestParam Integer reviewId) {
        Review foundReview = null;
        for(Review r : reviewRepo.findAll()){
            if(r.getId() == reviewId){
                foundReview = r;
            }
        }
        if(foundReview != null){
            reviewRepo.delete(foundReview);
        }

        Optional<Studio> foundStudio = studioRepo.findById(studioId);
        if(foundStudio.isEmpty()){
            return "redirect:/admin";
        }

        return "redirect:/studio?id=" + studioId;
    }

    @RequestMapping("/deleteScreenshot")
    public String deleteScreenshot(@RequestParam Integer screenshotId) {
        Screenshot foundScreenshot = null;
        for(Screenshot p : screenshotRepo.findAll()){
            if(p.getId() == screenshotId){
                foundScreenshot = p;
            }
        }

        if(foundScreenshot != null){
            screenshotRepo.delete(foundScreenshot);
        } else {
            return "redirect:/admin";
        }

        Optional<Studio> foundStudio = studioRepo.findById(foundScreenshot.getStudio().getId());
        if(foundStudio.isEmpty()){
            return "redirect:/admin";
        }

        Studio existingStudio = foundStudio.get();

        return "redirect:/studio?id=" + existingStudio.getId();
    }

    @RequestMapping("/deleteAward")
    public String deleteAward(@RequestParam Integer awardId) {
        Award foundAward = null;
        for(Award a : awardRepo.findAll()){
            if(a.getId() == awardId){
                foundAward = a;
            }
        }

        if(foundAward != null){
            awardRepo.delete(foundAward);
        } else {
            return "redirect:/admin";
        }

        Optional<Studio> foundStudio = studioRepo.findById(foundAward.getStudio().getId());
        if(foundStudio.isEmpty()){
            return "redirect:/admin";
        }
        Studio existingStudio = foundStudio.get();

        existingStudio.getAwards().remove(foundAward);
        return "redirect:/studio?id=" + existingStudio.getId();
    }
}
