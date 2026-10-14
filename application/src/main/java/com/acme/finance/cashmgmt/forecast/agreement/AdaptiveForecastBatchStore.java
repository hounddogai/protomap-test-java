package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive forecast batches by code. */
public interface AdaptiveForecastBatchStore {
    Optional<AdaptiveForecastBatch> find(String code);

    void save(AdaptiveForecastBatch item);

    boolean remove(String code);

    List<AdaptiveForecastBatch> list();
}
