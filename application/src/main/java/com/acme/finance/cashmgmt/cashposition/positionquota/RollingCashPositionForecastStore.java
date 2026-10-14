package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.List;
import java.util.Optional;

/** Keeps rolling cash position forecasts by code. */
public interface RollingCashPositionForecastStore {
    Optional<RollingCashPositionForecast> find(String code);

    void save(RollingCashPositionForecast item);

    boolean remove(String code);

    List<RollingCashPositionForecast> list();
}
