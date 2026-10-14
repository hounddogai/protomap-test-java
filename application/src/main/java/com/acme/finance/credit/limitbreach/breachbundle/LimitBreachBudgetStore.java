package com.acme.finance.credit.limitbreach.breachbundle;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach budgets by code. */
public interface LimitBreachBudgetStore {
    Optional<LimitBreachBudget> find(String code);

    void save(LimitBreachBudget item);

    boolean remove(String code);

    List<LimitBreachBudget> list();
}
