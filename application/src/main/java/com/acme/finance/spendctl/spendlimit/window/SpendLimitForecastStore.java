package com.acme.finance.spendctl.spendlimit.window;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit forecasts by code. */
public interface SpendLimitForecastStore {
    Optional<SpendLimitForecast> find(String code);

    void save(SpendLimitForecast item);

    boolean remove(String code);

    List<SpendLimitForecast> list();
}
