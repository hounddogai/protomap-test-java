package com.acme.finance.cashmgmt.forecast.template;

import java.util.List;
import java.util.Optional;

/** Keeps forecast overrides by code. */
public interface ForecastOverrideStore {
    Optional<ForecastOverride> find(String code);

    void save(ForecastOverride item);

    boolean remove(String code);

    List<ForecastOverride> list();
}
