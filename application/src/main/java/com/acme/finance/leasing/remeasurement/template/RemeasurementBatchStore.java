package com.acme.finance.leasing.remeasurement.template;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement batches by code. */
public interface RemeasurementBatchStore {
    Optional<RemeasurementBatch> find(String code);

    void save(RemeasurementBatch item);

    boolean remove(String code);

    List<RemeasurementBatch> list();
}
