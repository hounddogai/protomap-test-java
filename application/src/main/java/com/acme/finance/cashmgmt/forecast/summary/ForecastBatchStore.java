package com.acme.finance.cashmgmt.forecast.summary;

import java.util.List;
import java.util.Optional;

/** Keeps forecast batches by code. */
public interface ForecastBatchStore {
    Optional<ForecastBatch> find(String code);

    void save(ForecastBatch item);

    boolean remove(String code);

    List<ForecastBatch> list();
}
