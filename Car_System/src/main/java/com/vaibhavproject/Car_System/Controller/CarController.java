package com.vaibhavproject.Car_System.Controller;

import com.vaibhavproject.Car_System.Repository.CarRepository;
import com.vaibhavproject.Car_System.model.Car;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class CarController {

    @Autowired
    CarRepository carRepository;

    @PostMapping("/addcars")
    public ResponseEntity<Car> addCar(@RequestBody Car car) {
        Car savedCar = carRepository.save(car);
        return ResponseEntity.ok(savedCar);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Car>> searchCars(
            @RequestParam(required = false) String location,
            @RequestParam(required = false) String transmission,
            @RequestParam(required = false) String fuelType,
            @RequestParam(required = false) Integer capacity) {

        List<Car> results = carRepository.searchCars(location, transmission, fuelType, capacity);
        return ResponseEntity.ok(results);
    }
    @GetMapping(value = "/allcarlist")
    public ResponseEntity<List<Car>> getAllCars() {
        List<Car> cars = carRepository.findAll();
        return ResponseEntity.ok(cars);

    }

}
