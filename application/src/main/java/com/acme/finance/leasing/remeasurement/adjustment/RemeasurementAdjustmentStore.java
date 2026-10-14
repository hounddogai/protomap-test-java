package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement adjustments by code. */
public interface RemeasurementAdjustmentStore {
    Optional<RemeasurementAdjustment> find(String code);

    void save(RemeasurementAdjustment item);

    boolean remove(String code);

    List<RemeasurementAdjustment> list();
}
