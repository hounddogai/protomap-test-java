package com.acme.finance.leasing.remeasurement.metric;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement mappings by code. */
public interface RemeasurementMappingStore {
    Optional<RemeasurementMapping> find(String code);

    void save(RemeasurementMapping item);

    boolean remove(String code);

    List<RemeasurementMapping> list();
}
