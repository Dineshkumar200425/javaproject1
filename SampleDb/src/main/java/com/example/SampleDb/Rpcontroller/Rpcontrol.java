package com.example.SampleDb.Rpcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SampleDb.Rpentity.Rpent;
import com.example.SampleDb.Rpservices.Rpserve;

@RestController
@RequestMapping("/home")
public class Rpcontrol {
	@Autowired
	Rpserve js;
@PostMapping("/load")
public Rpent method1(@RequestBody Rpent  rt) {
	return this.js.method(rt);
}
}
