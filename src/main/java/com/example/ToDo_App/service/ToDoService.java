package com.example.ToDo_App.service;

import com.example.ToDo_App.ToDo;
import com.example.ToDo_App.repo.ToDoRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ToDoService {

    @Autowired
    ToDoRepo toDoRepo;


   public List<ToDo> getAllTodoItems()
    {
        List<ToDo> todoList = new ArrayList<>();
        for (ToDo task : toDoRepo.findAll())
        {
            todoList.add(task);
        }
        return todoList;
    }

   public ToDo getTodoItemsById(Long Id)
    {
        return toDoRepo.findById(Id).get(); // Example ID, replace with actual logic
    }

   public boolean updateStatus(Long Id)
    {
        ToDo todoItem =getTodoItemsById(Id);
        todoItem.setStatus("Completed");
        return saveOrUpdateTodoItem(todoItem);
    }

  public boolean saveOrUpdateTodoItem(ToDo toDo)
    {
        ToDo updtObj= toDoRepo.save(toDo);
        if( getTodoItemsById(updtObj.getId()) != null)
        {
            return true; // Save failed
        }
        return false; // Assuming save is successful
    }

    public boolean deleteTodoItem(long id) {
        toDoRepo.deleteById(id);

        if (toDoRepo.findById(id).isEmpty()) {
            return true;
        }

        return false;
    }


}
