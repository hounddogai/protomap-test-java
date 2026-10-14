package com.acme.finance.leasing.remeasurement.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps rolling remeasurement mappings by code. */
public interface RollingRemeasurementMappingStore {
    Optional<RollingRemeasurementMapping> find(String code);

    void save(RollingRemeasurementMapping item);

    boolean remove(String code);

    List<RollingRemeasurementMapping> list();
}
