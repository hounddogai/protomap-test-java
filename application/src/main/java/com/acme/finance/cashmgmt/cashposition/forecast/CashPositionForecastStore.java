package com.acme.finance.cashmgmt.cashposition.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps cash position forecasts by code. */
public interface CashPositionForecastStore {
    Optional<CashPositionForecast> find(String code);

    void save(CashPositionForecast item);

    boolean remove(String code);

    List<CashPositionForecast> list();
}
