package com.acme.finance.leasing.remeasurement.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps lenient remeasurement rollups by code. */
public interface LenientRemeasurementRollupStore {
    Optional<LenientRemeasurementRollup> find(String code);

    void save(LenientRemeasurementRollup item);

    boolean remove(String code);

    List<LenientRemeasurementRollup> list();
}
