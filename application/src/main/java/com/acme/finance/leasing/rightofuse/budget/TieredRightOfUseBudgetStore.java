package com.acme.finance.leasing.rightofuse.budget;

import java.util.List;
import java.util.Optional;

/** Keeps tiered right of use budgets by code. */
public interface TieredRightOfUseBudgetStore {
    Optional<TieredRightOfUseBudget> find(String code);

    void save(TieredRightOfUseBudget item);

    boolean remove(String code);

    List<TieredRightOfUseBudget> list();
}
