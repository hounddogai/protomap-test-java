package com.acme.finance.fpna.planversion.preference;

import java.util.List;
import java.util.Optional;

/** Keeps plan version budgets by code. */
public interface PlanVersionBudgetStore {
    Optional<PlanVersionBudget> find(String code);

    void save(PlanVersionBudget item);

    boolean remove(String code);

    List<PlanVersionBudget> list();
}
