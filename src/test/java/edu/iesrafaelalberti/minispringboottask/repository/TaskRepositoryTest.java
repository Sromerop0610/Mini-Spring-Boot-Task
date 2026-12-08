package edu.iesrafaelalberti.minispringboottask.repository;

import edu.iesrafaelalberti.minispringboottask.Task;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class TaskRepositoryTest {

    @Autowired
    private TaskRepository repository;

    @Test
    void persistsAndLoadsTaskFromDatabase() {
        Task saved = repository.saveAndFlush(new Task("Repasar JPA"));

        Task loaded = repository.findById(saved.getId()).orElseThrow();

        assertThat(loaded.getTitle()).isEqualTo("Repasar JPA");
        assertThat(loaded.isCompleted()).isFalse();
    }
}
