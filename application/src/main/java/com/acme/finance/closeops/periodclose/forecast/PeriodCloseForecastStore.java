package com.acme.finance.closeops.periodclose.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps period close forecasts by code. */
public interface PeriodCloseForecastStore {
    Optional<PeriodCloseForecast> find(String code);

    void save(PeriodCloseForecast item);

    boolean remove(String code);

    List<PeriodCloseForecast> list();
}
