package org.example1.voting.service;

import org.example1.voting.Repo.VRepo;
import org.example1.voting.entity.VEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class VService {

    @Autowired
    private VRepo repo;



    public VEntity storeData(VEntity v){//VEntity all data
    if(v.getAge()>=18){
       v.setEligible(true);
   }
    return repo.save(v);
    }

}
