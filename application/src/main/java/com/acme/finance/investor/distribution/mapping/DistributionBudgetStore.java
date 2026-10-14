package com.acme.finance.investor.distribution.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps distribution budgets by code. */
public interface DistributionBudgetStore {
    Optional<DistributionBudget> find(String code);

    void save(DistributionBudget item);

    boolean remove(String code);

    List<DistributionBudget> list();
}
