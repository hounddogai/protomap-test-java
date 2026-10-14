package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.List;
import java.util.Optional;

/** Keeps primary sweep forecasts by code. */
public interface PrimarySweepForecastStore {
    Optional<PrimarySweepForecast> find(String code);

    void save(PrimarySweepForecast item);

    boolean remove(String code);

    List<PrimarySweepForecast> list();
}
