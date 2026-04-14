package web.service;

import web.model.Car;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CarService {
    private final List<Car> cars;
    public CarService() {
        cars = new ArrayList<>();
        cars.add(new Car("BMW", "X5", 2020));
        cars.add(new Car("Audi", "A6", 2021));
        cars.add(new Car("Mercedes", "E-Class", 2022));
        cars.add(new Car("Toyota", "Camry", 2019));
        cars.add(new Car("Honda", "Civic", 2023));
    }
    public List<Car> getCars(int count) {
        if (count >= 5) {
            return new ArrayList<>(cars);
        }
        return new ArrayList<>(cars.subList(0, count));
    }
}