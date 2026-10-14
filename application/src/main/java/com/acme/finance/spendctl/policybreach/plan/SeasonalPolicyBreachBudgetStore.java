package com.acme.finance.spendctl.policybreach.plan;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal policy breach budgets by code. */
public interface SeasonalPolicyBreachBudgetStore {
    Optional<SeasonalPolicyBreachBudget> find(String code);

    void save(SeasonalPolicyBreachBudget item);

    boolean remove(String code);

    List<SeasonalPolicyBreachBudget> list();
}
