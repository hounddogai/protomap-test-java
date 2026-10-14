package com.acme.finance.investor.capitalcall.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps legacy capital call forecasts by code. */
public interface LegacyCapitalCallForecastStore {
    Optional<LegacyCapitalCallForecast> find(String code);

    void save(LegacyCapitalCallForecast item);

    boolean remove(String code);

    List<LegacyCapitalCallForecast> list();
}
