package com.example.ToDo_App.controller;


import com.example.ToDo_App.ToDo;
import org.springframework.stereotype.Controller;
import com.example.ToDo_App.service.ToDoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class TodoController {
    @Autowired
    private ToDoService tDS;

    @GetMapping({"/", "viewtodos"})
    public String viewAllTodos(Model model, @ModelAttribute("message") String message) {
        model.addAttribute("todos", tDS.getAllTodoItems());
        model.addAttribute("message", message);
        return "viewtodos";
    }

    @GetMapping("/updateToDoStatus/{id}")
    public String updateToDoStatus(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (tDS.updateStatus(id)) {
            redirectAttributes.addFlashAttribute("message", "Update Success");
            return "redirect:/viewtodos";
        }

        redirectAttributes.addFlashAttribute("message", "Update Failure");
        return "redirect:/viewtodos";
    }


    @GetMapping("/addtodo")
    public String showAddTodoForm(Model model) {
        model.addAttribute("todo", new ToDo());
        return "addtodo";
    }

    @PostMapping("/saveToDoItem")
    public String saveToDoItem(@ModelAttribute("todo") ToDo todo, RedirectAttributes redirectAttributes) {
        if (tDS.saveOrUpdateTodoItem(todo)) {
            redirectAttributes.addFlashAttribute("message", "Save Success");
            return "redirect:/viewtodos";
        }

        redirectAttributes.addFlashAttribute("message", "Save Failure");
        return "redirect:/addtodo";
    }



    @GetMapping("/edit/{id}")
    public String editTodoItem(@PathVariable Long id, Model model) {
        model.addAttribute("todo", tDS.getTodoItemsById(id));
        return "edit";
    }

    @PostMapping("/editSaveToDoItem")
    public String editSaveToDoItem(@ModelAttribute("todo") ToDo todo, RedirectAttributes redirectAttributes)
    {
        if(tDS.saveOrUpdateTodoItem(todo)) {
            redirectAttributes.addFlashAttribute("message", "Edit Success");
            return "redirect:/viewtodos";
        }

        redirectAttributes.addFlashAttribute("message", "Edit Failure");
        return "redirect:/edit/" + todo.getId();
    }

    @GetMapping("/delete/{id}")
    public String deleteTodoItem(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        boolean isDeleted = tDS.deleteTodoItem(id);

        if (isDeleted) {
            redirectAttributes.addFlashAttribute("message", "Todo item deleted successfully");
        } else {
            redirectAttributes.addFlashAttribute("message", "Todo item not found or could not be deleted");
        }

        return "redirect:/viewtodos";
    }

}
