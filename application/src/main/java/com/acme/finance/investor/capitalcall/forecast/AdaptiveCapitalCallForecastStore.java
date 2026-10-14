package com.acme.finance.investor.capitalcall.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive capital call forecasts by code. */
public interface AdaptiveCapitalCallForecastStore {
    Optional<AdaptiveCapitalCallForecast> find(String code);

    void save(AdaptiveCapitalCallForecast item);

    boolean remove(String code);

    List<AdaptiveCapitalCallForecast> list();
}
