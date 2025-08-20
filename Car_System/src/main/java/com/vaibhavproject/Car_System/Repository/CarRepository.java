package com.vaibhavproject.Car_System.Repository;

import com.vaibhavproject.Car_System.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {

    @Query("SELECT c FROM Car c WHERE " +
            "(:location IS NULL OR c.location = :location) AND " +
            "(:transmission IS NULL OR c.transmission = :transmission) AND " +
            "(:fuelType IS NULL OR c.fuelType = :fuelType) AND " +
            "(:capacity IS NULL OR c.capacity = :capacity)")
    @GetMapping("/search")
    List<Car> searchCars(@Param("location") String location,
                         @Param("transmission") String transmission,
                         @Param("fuelType") String fuelType,
                         @Param("capacity") int capacity);



}



