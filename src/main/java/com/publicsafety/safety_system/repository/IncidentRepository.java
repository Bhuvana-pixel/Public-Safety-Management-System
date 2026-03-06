package com.publicsafety.safety_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.publicsafety.safety_system.model.Incident;

public interface IncidentRepository extends JpaRepository<Incident, Long> {

}