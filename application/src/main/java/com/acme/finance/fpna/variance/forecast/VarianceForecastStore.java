package com.acme.finance.fpna.variance.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps variance forecasts by code. */
public interface VarianceForecastStore {
    Optional<VarianceForecast> find(String code);

    void save(VarianceForecast item);

    boolean remove(String code);

    List<VarianceForecast> list();
}
