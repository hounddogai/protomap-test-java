package com.acme.finance.cashmgmt.forecast.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps weighted forecast cycles by code. */
public interface WeightedForecastCycleStore {
    Optional<WeightedForecastCycle> find(String code);

    void save(WeightedForecastCycle item);

    boolean remove(String code);

    List<WeightedForecastCycle> list();
}
