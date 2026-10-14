package com.acme.finance.fpna.headcountplan.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan budgets by code. */
public interface HeadcountPlanBudgetStore {
    Optional<HeadcountPlanBudget> find(String code);

    void save(HeadcountPlanBudget item);

    boolean remove(String code);

    List<HeadcountPlanBudget> list();
}
