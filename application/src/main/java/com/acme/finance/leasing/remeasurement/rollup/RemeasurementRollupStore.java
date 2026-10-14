package com.acme.finance.leasing.remeasurement.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement rollups by code. */
public interface RemeasurementRollupStore {
    Optional<RemeasurementRollup> find(String code);

    void save(RemeasurementRollup item);

    boolean remove(String code);

    List<RemeasurementRollup> list();
}
