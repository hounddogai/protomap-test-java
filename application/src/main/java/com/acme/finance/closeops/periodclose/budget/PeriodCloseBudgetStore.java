package com.acme.finance.closeops.periodclose.budget;

import java.util.List;
import java.util.Optional;

/** Keeps period close budgets by code. */
public interface PeriodCloseBudgetStore {
    Optional<PeriodCloseBudget> find(String code);

    void save(PeriodCloseBudget item);

    boolean remove(String code);

    List<PeriodCloseBudget> list();
}
