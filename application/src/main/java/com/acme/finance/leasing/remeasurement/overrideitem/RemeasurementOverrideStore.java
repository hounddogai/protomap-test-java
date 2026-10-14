package com.acme.finance.leasing.remeasurement.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement overrides by code. */
public interface RemeasurementOverrideStore {
    Optional<RemeasurementOverride> find(String code);

    void save(RemeasurementOverride item);

    boolean remove(String code);

    List<RemeasurementOverride> list();
}
