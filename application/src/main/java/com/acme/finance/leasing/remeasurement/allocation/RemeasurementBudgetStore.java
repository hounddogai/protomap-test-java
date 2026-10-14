package com.acme.finance.leasing.remeasurement.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement budgets by code. */
public interface RemeasurementBudgetStore {
    Optional<RemeasurementBudget> find(String code);

    void save(RemeasurementBudget item);

    boolean remove(String code);

    List<RemeasurementBudget> list();
}
