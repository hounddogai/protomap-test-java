package com.acme.finance.cashmgmt.forecast.budget;

import java.util.List;
import java.util.Optional;

/** Keeps forecast budgets by code. */
public interface ForecastBudgetStore {
    Optional<ForecastBudget> find(String code);

    void save(ForecastBudget item);

    boolean remove(String code);

    List<ForecastBudget> list();
}
