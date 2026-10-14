package com.acme.finance.investor.allocation.entry;

import java.util.List;
import java.util.Optional;

/** Keeps allocation plans by code. */
public interface AllocationPlanStore {
    Optional<AllocationPlan> find(String code);

    void save(AllocationPlan item);

    boolean remove(String code);

    List<AllocationPlan> list();
}
