package br.com.carolineanjos.todo_list.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.carolineanjos.todo_list.entity.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long> {
    
}
