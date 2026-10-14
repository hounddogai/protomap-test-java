package com.acme.finance.leasing.remeasurement.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement profiles by code. */
public interface RemeasurementProfileStore {
    Optional<RemeasurementProfile> find(String code);

    void save(RemeasurementProfile item);

    boolean remove(String code);

    List<RemeasurementProfile> list();
}
