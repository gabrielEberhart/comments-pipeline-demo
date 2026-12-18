package edu.shadsluiter.comments.controllers;

import edu.shadsluiter.comments.model.AppComment;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import edu.shadsluiter.comments.data.CommentsDAO;

import java.util.ArrayList;
import java.util.List;

@Controller
public class MainController {

    // Simple in-memory DAO instance for now
    private final CommentsDAO commentsDAO = new CommentsDAO();

    // Show the page with the list of comments
    @GetMapping("/")
    public String index(Model model, @RequestParam String query) {
        List<AppComment> allComments = commentsDAO.getComments();

        //? set model based on if queries
        if ("".equals(query)) {
            model.addAttribute("comments", allComments);
        } else {
            // show filtered queries
            List<AppComment> filteredComments = new ArrayList<>();
            for (AppComment comment : allComments) {
                if (query.equalsIgnoreCase(comment.getAuthor())) {
                    filteredComments.add(comment);
                }
            }

            model.addAttribute("comments", filteredComments);
        }

        return "index";
    }

    // Handle the form submission
    @PostMapping("/submitComment")
    public String submitComment(String author, String content) {
        commentsDAO.addComment(author, content);

        // PRG pattern: redirect so refresh doesn’t resubmit the form
        return "redirect:/";
    }

}
