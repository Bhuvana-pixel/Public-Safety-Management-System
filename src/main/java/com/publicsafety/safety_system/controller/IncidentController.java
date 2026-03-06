package com.publicsafety.safety_system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.publicsafety.safety_system.model.Incident;
import com.publicsafety.safety_system.repository.IncidentRepository;

@RestController
@RequestMapping("/incidents")
public class IncidentController {

    @Autowired
    private IncidentRepository repo;

    @PostMapping
    public Incident createIncident(@RequestBody Incident incident){
        return repo.save(incident);
    }

    @GetMapping
    public List<Incident> getAllIncidents(){
        return repo.findAll();
    }
}