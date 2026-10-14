package com.acme.finance.leasing.remeasurement.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps strict remeasurement budgets by code. */
public interface StrictRemeasurementBudgetStore {
    Optional<StrictRemeasurementBudget> find(String code);

    void save(StrictRemeasurementBudget item);

    boolean remove(String code);

    List<StrictRemeasurementBudget> list();
}
