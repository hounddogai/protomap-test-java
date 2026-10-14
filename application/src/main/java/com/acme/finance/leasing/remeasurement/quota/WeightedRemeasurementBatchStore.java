package com.acme.finance.leasing.remeasurement.quota;

import java.util.List;
import java.util.Optional;

/** Keeps weighted remeasurement batches by code. */
public interface WeightedRemeasurementBatchStore {
    Optional<WeightedRemeasurementBatch> find(String code);

    void save(WeightedRemeasurementBatch item);

    boolean remove(String code);

    List<WeightedRemeasurementBatch> list();
}
