package web.dao;

import web.model.Car;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class CarDaoImp implements CarDao {

    private List<Car> cars;
    private void init() {
        cars = new ArrayList<>();
        cars.add(new Car("BMW", "X5", 2020));
        cars.add(new Car("Audi", "A6", 2021));
        cars.add(new Car("Mercedes", "E-Class", 2022));
        cars.add(new Car("Toyota", "Camry", 2019));
        cars.add(new Car("Honda", "Civic", 2023));
    }
    @Override
    public List<Car> findAll() {
        if (cars == null) init();
        return new ArrayList<>(cars);
    }
    @Override
    public List<Car> findWithLimit(int count) {
        if (cars == null) init();
        if (count >= cars.size()) {
            return new ArrayList<>(cars);
        }
        return new ArrayList<>(cars.subList(0, count));
    }
}