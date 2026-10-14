package com.acme.finance.fpna.headcountplan.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps fallback headcount plan budgets by code. */
public interface FallbackHeadcountPlanBudgetStore {
    Optional<FallbackHeadcountPlanBudget> find(String code);

    void save(FallbackHeadcountPlanBudget item);

    boolean remove(String code);

    List<FallbackHeadcountPlanBudget> list();
}
