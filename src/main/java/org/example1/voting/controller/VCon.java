package org.example1.voting.controller;

import org.example1.voting.entity.VEntity;
import org.example1.voting.service.VService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VCon {
  @Autowired
  private VService ser;

    @PostMapping("/add")
    public VEntity add(@RequestBody VEntity v){

        return ser.storeData(v);

    }
}
