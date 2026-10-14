package com.acme.finance.revrec.schedule.globalschedulebatch;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive schedule forecasts by code. */
public interface AdaptiveScheduleForecastStore {
    Optional<AdaptiveScheduleForecast> find(String code);

    void save(AdaptiveScheduleForecast item);

    boolean remove(String code);

    List<AdaptiveScheduleForecast> list();
}
