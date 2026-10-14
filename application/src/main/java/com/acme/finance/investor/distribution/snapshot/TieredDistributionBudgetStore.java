package com.acme.finance.investor.distribution.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps tiered distribution budgets by code. */
public interface TieredDistributionBudgetStore {
    Optional<TieredDistributionBudget> find(String code);

    void save(TieredDistributionBudget item);

    boolean remove(String code);

    List<TieredDistributionBudget> list();
}
