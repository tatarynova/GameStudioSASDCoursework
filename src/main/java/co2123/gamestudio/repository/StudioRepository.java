package co2123.gamestudio.repository;

import co2123.gamestudio.model.Studio;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface StudioRepository extends CrudRepository<Studio, Integer>  {
    List<Studio> findByName(String name);
}
