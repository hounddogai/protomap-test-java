package com.acme.finance.leasing.remeasurement.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement snapshots by code. */
public interface RemeasurementSnapshotStore {
    Optional<RemeasurementSnapshot> find(String code);

    void save(RemeasurementSnapshot item);

    boolean remove(String code);

    List<RemeasurementSnapshot> list();
}
