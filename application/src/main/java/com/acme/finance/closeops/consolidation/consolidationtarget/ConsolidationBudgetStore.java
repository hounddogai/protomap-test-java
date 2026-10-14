package com.acme.finance.closeops.consolidation.consolidationtarget;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation budgets by code. */
public interface ConsolidationBudgetStore {
    Optional<ConsolidationBudget> find(String code);

    void save(ConsolidationBudget item);

    boolean remove(String code);

    List<ConsolidationBudget> list();
}
