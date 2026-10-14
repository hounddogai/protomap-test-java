package com.acme.finance.closeops.accrual.tier;

import java.util.List;
import java.util.Optional;

/** Keeps accrual budgets by code. */
public interface AccrualBudgetStore {
    Optional<AccrualBudget> find(String code);

    void save(AccrualBudget item);

    boolean remove(String code);

    List<AccrualBudget> list();
}
