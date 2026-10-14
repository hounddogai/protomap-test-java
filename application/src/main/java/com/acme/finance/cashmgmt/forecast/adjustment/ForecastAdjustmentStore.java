package com.acme.finance.cashmgmt.forecast.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps forecast adjustments by code. */
public interface ForecastAdjustmentStore {
    Optional<ForecastAdjustment> find(String code);

    void save(ForecastAdjustment item);

    boolean remove(String code);

    List<ForecastAdjustment> list();
}
