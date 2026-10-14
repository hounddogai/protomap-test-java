package com.acme.finance.leasing.remeasurement.metric;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement requests by code. */
public interface RemeasurementRequestStore {
    Optional<RemeasurementRequest> find(String code);

    void save(RemeasurementRequest item);

    boolean remove(String code);

    List<RemeasurementRequest> list();
}
