package com.acme.finance.investor.distribution.budget;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal distribution budgets by code. */
public interface SeasonalDistributionBudgetStore {
    Optional<SeasonalDistributionBudget> find(String code);

    void save(SeasonalDistributionBudget item);

    boolean remove(String code);

    List<SeasonalDistributionBudget> list();
}
