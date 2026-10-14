package com.acme.finance.credit.limitbreach.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps global limit breach budgets by code. */
public interface GlobalLimitBreachBudgetStore {
    Optional<GlobalLimitBreachBudget> find(String code);

    void save(GlobalLimitBreachBudget item);

    boolean remove(String code);

    List<GlobalLimitBreachBudget> list();
}
