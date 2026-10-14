package com.acme.finance.fpna.planversion.profile;

import java.util.List;
import java.util.Optional;

/** Keeps pending plan version budgets by code. */
public interface PendingPlanVersionBudgetStore {
    Optional<PendingPlanVersionBudget> find(String code);

    void save(PendingPlanVersionBudget item);

    boolean remove(String code);

    List<PendingPlanVersionBudget> list();
}
