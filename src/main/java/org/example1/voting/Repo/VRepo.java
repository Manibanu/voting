package org.example1.voting.Repo;

import org.example1.voting.entity.VEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface VRepo extends JpaRepository<VEntity, Integer> {

}
