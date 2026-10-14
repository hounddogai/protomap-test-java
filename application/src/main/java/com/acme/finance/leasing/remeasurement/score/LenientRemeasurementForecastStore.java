package com.acme.finance.leasing.remeasurement.score;

import java.util.List;
import java.util.Optional;

/** Keeps lenient remeasurement forecasts by code. */
public interface LenientRemeasurementForecastStore {
    Optional<LenientRemeasurementForecast> find(String code);

    void save(LenientRemeasurementForecast item);

    boolean remove(String code);

    List<LenientRemeasurementForecast> list();
}
