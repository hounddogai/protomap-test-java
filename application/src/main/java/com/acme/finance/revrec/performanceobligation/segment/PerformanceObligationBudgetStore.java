package com.acme.finance.revrec.performanceobligation.segment;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation budgets by code. */
public interface PerformanceObligationBudgetStore {
    Optional<PerformanceObligationBudget> find(String code);

    void save(PerformanceObligationBudget item);

    boolean remove(String code);

    List<PerformanceObligationBudget> list();
}
