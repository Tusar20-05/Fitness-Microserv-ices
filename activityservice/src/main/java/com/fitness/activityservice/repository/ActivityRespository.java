package com.fitness.activityservice.repository;

import com.fitness.activityservice.model.Activity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ActivityRespository extends JpaRepository<Activity,String> {

    List<Activity> findByUserId(String userId);
}
