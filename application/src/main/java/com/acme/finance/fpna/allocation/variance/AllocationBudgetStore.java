package com.acme.finance.fpna.allocation.variance;

import java.util.List;
import java.util.Optional;

/** Keeps allocation budgets by code. */
public interface AllocationBudgetStore {
    Optional<AllocationBudget> find(String code);

    void save(AllocationBudget item);

    boolean remove(String code);

    List<AllocationBudget> list();
}
