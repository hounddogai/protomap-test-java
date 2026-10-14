package com.acme.finance.closeops.reconciliation.budget;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation budgets by code. */
public interface ReconciliationBudgetStore {
    Optional<ReconciliationBudget> find(String code);

    void save(ReconciliationBudget item);

    boolean remove(String code);

    List<ReconciliationBudget> list();
}
