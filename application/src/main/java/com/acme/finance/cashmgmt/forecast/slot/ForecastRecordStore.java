package com.acme.finance.cashmgmt.forecast.slot;

import java.util.List;
import java.util.Optional;

/** Keeps forecast records by code. */
public interface ForecastRecordStore {
    Optional<ForecastRecord> find(String code);

    void save(ForecastRecord item);

    boolean remove(String code);

    List<ForecastRecord> list();
}
