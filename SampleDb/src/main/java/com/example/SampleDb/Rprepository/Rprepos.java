package com.example.SampleDb.Rprepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SampleDb.Rpentity.Rpent;

public interface Rprepos extends JpaRepository<Rpent, Integer> {

}
