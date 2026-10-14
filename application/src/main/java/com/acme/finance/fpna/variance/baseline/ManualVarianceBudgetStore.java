package com.acme.finance.fpna.variance.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps manual variance budgets by code. */
public interface ManualVarianceBudgetStore {
    Optional<ManualVarianceBudget> find(String code);

    void save(ManualVarianceBudget item);

    boolean remove(String code);

    List<ManualVarianceBudget> list();
}
