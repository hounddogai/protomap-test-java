package com.acme.finance.leasing.remeasurement.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement targets by code. */
public interface RemeasurementTargetStore {
    Optional<RemeasurementTarget> find(String code);

    void save(RemeasurementTarget item);

    boolean remove(String code);

    List<RemeasurementTarget> list();
}
