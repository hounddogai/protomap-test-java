package com.acme.finance.cashmgmt.sweep.score;

import java.util.List;
import java.util.Optional;

/** Keeps sweep budgets by code. */
public interface SweepBudgetStore {
    Optional<SweepBudget> find(String code);

    void save(SweepBudget item);

    boolean remove(String code);

    List<SweepBudget> list();
}
