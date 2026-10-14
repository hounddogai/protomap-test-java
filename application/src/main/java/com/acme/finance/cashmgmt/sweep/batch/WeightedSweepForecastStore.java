package com.acme.finance.cashmgmt.sweep.batch;

import java.util.List;
import java.util.Optional;

/** Keeps weighted sweep forecasts by code. */
public interface WeightedSweepForecastStore {
    Optional<WeightedSweepForecast> find(String code);

    void save(WeightedSweepForecast item);

    boolean remove(String code);

    List<WeightedSweepForecast> list();
}
