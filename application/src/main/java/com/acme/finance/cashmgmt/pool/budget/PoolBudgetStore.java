package com.acme.finance.cashmgmt.pool.budget;

import java.util.List;
import java.util.Optional;

/** Keeps pool budgets by code. */
public interface PoolBudgetStore {
    Optional<PoolBudget> find(String code);

    void save(PoolBudget item);

    boolean remove(String code);

    List<PoolBudget> list();
}
