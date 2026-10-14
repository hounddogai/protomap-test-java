package com.acme.finance.leasing.remeasurement.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement checkpoints by code. */
public interface RemeasurementCheckpointStore {
    Optional<RemeasurementCheckpoint> find(String code);

    void save(RemeasurementCheckpoint item);

    boolean remove(String code);

    List<RemeasurementCheckpoint> list();
}
