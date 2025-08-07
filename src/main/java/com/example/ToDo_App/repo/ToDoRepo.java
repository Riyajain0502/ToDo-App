package com.example.ToDo_App.repo;

import com.example.ToDo_App.ToDo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ToDoRepo extends JpaRepository<ToDo, Long> {
    // This interface will automatically provide CRUD operations for ToDo entities
    // No additional methods are needed unless custom queries are required
}
