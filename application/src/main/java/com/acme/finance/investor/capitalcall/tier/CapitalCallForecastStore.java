package com.acme.finance.investor.capitalcall.tier;

import java.util.List;
import java.util.Optional;

/** Keeps capital call forecasts by code. */
public interface CapitalCallForecastStore {
    Optional<CapitalCallForecast> find(String code);

    void save(CapitalCallForecast item);

    boolean remove(String code);

    List<CapitalCallForecast> list();
}
