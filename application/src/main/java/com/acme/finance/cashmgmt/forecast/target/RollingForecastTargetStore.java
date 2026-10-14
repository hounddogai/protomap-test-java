package com.acme.finance.cashmgmt.forecast.target;

import java.util.List;
import java.util.Optional;

/** Keeps rolling forecast targets by code. */
public interface RollingForecastTargetStore {
    Optional<RollingForecastTarget> find(String code);

    void save(RollingForecastTarget item);

    boolean remove(String code);

    List<RollingForecastTarget> list();
}
