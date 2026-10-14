package com.acme.finance.cashmgmt.sweep.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps tiered sweep forecasts by code. */
public interface TieredSweepForecastStore {
    Optional<TieredSweepForecast> find(String code);

    void save(TieredSweepForecast item);

    boolean remove(String code);

    List<TieredSweepForecast> list();
}
