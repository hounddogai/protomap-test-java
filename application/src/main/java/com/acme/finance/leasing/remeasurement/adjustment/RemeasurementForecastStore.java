package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement forecasts by code. */
public interface RemeasurementForecastStore {
    Optional<RemeasurementForecast> find(String code);

    void save(RemeasurementForecast item);

    boolean remove(String code);

    List<RemeasurementForecast> list();
}
