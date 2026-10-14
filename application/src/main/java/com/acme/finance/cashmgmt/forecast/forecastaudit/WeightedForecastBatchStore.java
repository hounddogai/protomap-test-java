package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.List;
import java.util.Optional;

/** Keeps weighted forecast batches by code. */
public interface WeightedForecastBatchStore {
    Optional<WeightedForecastBatch> find(String code);

    void save(WeightedForecastBatch item);

    boolean remove(String code);

    List<WeightedForecastBatch> list();
}
