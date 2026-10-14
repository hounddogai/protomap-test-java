package com.acme.finance.fpna.planversion.preference;

import java.util.List;
import java.util.Optional;

/** Keeps plan version forecasts by code. */
public interface PlanVersionForecastStore {
    Optional<PlanVersionForecast> find(String code);

    void save(PlanVersionForecast item);

    boolean remove(String code);

    List<PlanVersionForecast> list();
}
