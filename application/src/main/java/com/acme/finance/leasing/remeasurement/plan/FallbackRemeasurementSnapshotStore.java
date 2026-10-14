package com.acme.finance.leasing.remeasurement.plan;

import java.util.List;
import java.util.Optional;

/** Keeps fallback remeasurement snapshots by code. */
public interface FallbackRemeasurementSnapshotStore {
    Optional<FallbackRemeasurementSnapshot> find(String code);

    void save(FallbackRemeasurementSnapshot item);

    boolean remove(String code);

    List<FallbackRemeasurementSnapshot> list();
}
