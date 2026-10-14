package com.acme.finance.taxops.taxreturn.profile;

import java.util.List;
import java.util.Optional;

/** Keeps tax return budgets by code. */
public interface TaxReturnBudgetStore {
    Optional<TaxReturnBudget> find(String code);

    void save(TaxReturnBudget item);

    boolean remove(String code);

    List<TaxReturnBudget> list();
}
