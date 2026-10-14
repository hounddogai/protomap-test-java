package com.acme.finance.cashmgmt.sweep.slot;

import java.util.List;
import java.util.Optional;

/** Keeps rolling sweep forecasts by code. */
public interface RollingSweepForecastStore {
    Optional<RollingSweepForecast> find(String code);

    void save(RollingSweepForecast item);

    boolean remove(String code);

    List<RollingSweepForecast> list();
}
