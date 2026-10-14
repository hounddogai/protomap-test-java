package com.acme.finance.leasing.remeasurement.plan;

import java.util.List;
import java.util.Optional;

/** Keeps strict remeasurement plans by code. */
public interface StrictRemeasurementPlanStore {
    Optional<StrictRemeasurementPlan> find(String code);

    void save(StrictRemeasurementPlan item);

    boolean remove(String code);

    List<StrictRemeasurementPlan> list();
}
