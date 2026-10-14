package com.acme.finance.fpna.variance.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps variance budgets by code. */
public interface VarianceBudgetStore {
    Optional<VarianceBudget> find(String code);

    void save(VarianceBudget item);

    boolean remove(String code);

    List<VarianceBudget> list();
}
