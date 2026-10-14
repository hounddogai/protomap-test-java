package com.acme.finance.fpna.driver.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps driver forecasts by code. */
public interface DriverForecastStore {
    Optional<DriverForecast> find(String code);

    void save(DriverForecast item);

    boolean remove(String code);

    List<DriverForecast> list();
}
