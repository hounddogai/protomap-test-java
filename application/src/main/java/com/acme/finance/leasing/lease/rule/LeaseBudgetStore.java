package com.acme.finance.leasing.lease.rule;

import java.util.List;
import java.util.Optional;

/** Keeps lease budgets by code. */
public interface LeaseBudgetStore {
    Optional<LeaseBudget> find(String code);

    void save(LeaseBudget item);

    boolean remove(String code);

    List<LeaseBudget> list();
}
