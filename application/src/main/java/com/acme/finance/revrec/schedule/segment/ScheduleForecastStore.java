package com.acme.finance.revrec.schedule.segment;

import java.util.List;
import java.util.Optional;

/** Keeps schedule forecasts by code. */
public interface ScheduleForecastStore {
    Optional<ScheduleForecast> find(String code);

    void save(ScheduleForecast item);

    boolean remove(String code);

    List<ScheduleForecast> list();
}
