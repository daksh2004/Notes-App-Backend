package Notes.App.demo.repository;

import Notes.App.demo.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface NoteRepository extends JpaRepository<Note, UUID> {
}
