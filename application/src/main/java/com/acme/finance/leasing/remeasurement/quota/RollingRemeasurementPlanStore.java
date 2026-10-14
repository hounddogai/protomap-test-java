package com.acme.finance.leasing.remeasurement.quota;

import java.util.List;
import java.util.Optional;

/** Keeps rolling remeasurement plans by code. */
public interface RollingRemeasurementPlanStore {
    Optional<RollingRemeasurementPlan> find(String code);

    void save(RollingRemeasurementPlan item);

    boolean remove(String code);

    List<RollingRemeasurementPlan> list();
}
