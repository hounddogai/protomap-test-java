package com.acme.finance.leasing.remeasurement.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement plans by code. */
public interface RemeasurementPlanStore {
    Optional<RemeasurementPlan> find(String code);

    void save(RemeasurementPlan item);

    boolean remove(String code);

    List<RemeasurementPlan> list();
}
