package com.acme.finance.leasing.remeasurement.summary;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement cycles by code. */
public interface RemeasurementCycleStore {
    Optional<RemeasurementCycle> find(String code);

    void save(RemeasurementCycle item);

    boolean remove(String code);

    List<RemeasurementCycle> list();
}
