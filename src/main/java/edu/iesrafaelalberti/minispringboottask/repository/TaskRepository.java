
package edu.iesrafaelalberti.minispringboottask.repository;

import edu.iesrafaelalberti.minispringboottask.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
