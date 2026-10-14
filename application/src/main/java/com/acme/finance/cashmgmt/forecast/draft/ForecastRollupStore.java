package com.acme.finance.cashmgmt.forecast.draft;

import java.util.List;
import java.util.Optional;

/** Keeps forecast rollups by code. */
public interface ForecastRollupStore {
    Optional<ForecastRollup> find(String code);

    void save(ForecastRollup item);

    boolean remove(String code);

    List<ForecastRollup> list();
}
