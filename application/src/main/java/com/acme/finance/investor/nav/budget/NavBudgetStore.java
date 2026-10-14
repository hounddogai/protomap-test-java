package com.acme.finance.investor.nav.budget;

import java.util.List;
import java.util.Optional;

/** Keeps nav budgets by code. */
public interface NavBudgetStore {
    Optional<NavBudget> find(String code);

    void save(NavBudget item);

    boolean remove(String code);

    List<NavBudget> list();
}
