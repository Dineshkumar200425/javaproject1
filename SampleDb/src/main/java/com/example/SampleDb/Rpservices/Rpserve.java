package com.example.SampleDb.Rpservices;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

import com.example.SampleDb.Rpentity.Rpent;
import com.example.SampleDb.Rprepository.Rprepos;
@Service
public class Rpserve {
	@Autowired
	Rprepos jr;
	
	public Rpent method(Rpent rp) {
		return jr.save(rp);
	}

}
