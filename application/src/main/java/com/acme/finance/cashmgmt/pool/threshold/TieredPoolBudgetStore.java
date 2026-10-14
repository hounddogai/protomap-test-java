package com.acme.finance.cashmgmt.pool.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps tiered pool budgets by code. */
public interface TieredPoolBudgetStore {
    Optional<TieredPoolBudget> find(String code);

    void save(TieredPoolBudget item);

    boolean remove(String code);

    List<TieredPoolBudget> list();
}
