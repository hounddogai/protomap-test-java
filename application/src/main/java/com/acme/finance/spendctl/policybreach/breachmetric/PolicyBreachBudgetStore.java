package com.acme.finance.spendctl.policybreach.breachmetric;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach budgets by code. */
public interface PolicyBreachBudgetStore {
    Optional<PolicyBreachBudget> find(String code);

    void save(PolicyBreachBudget item);

    boolean remove(String code);

    List<PolicyBreachBudget> list();
}
