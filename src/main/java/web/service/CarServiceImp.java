//CarServiceImp - реализация
package web.service;

import web.dao.CarDao;
import web.model.Car;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CarServiceImp implements CarService {

    private final CarDao carDao;

    @Autowired
    public CarServiceImp(CarDao carDao) {
        this.carDao = carDao;
    }
    @Override
    public List<Car> getAllCars() {
        return carDao.findAll();
    }
    @Override
    public List<Car> getCarsWithLimit(int count) {
        //Больше 5, значит все, ЗДЕСЬ (в сервисе)
        if (count > 5) {
            return carDao.findAll();  // больше 5 → все машины
        }
        return carDao.findWithLimit(count);  // ≤5 → первые count машин
    }
}