package com.acme.finance.investor.allocation.variance;

import java.util.List;
import java.util.Optional;

/** Keeps allocation cycles by code. */
public interface AllocationCycleStore {
    Optional<AllocationCycle> find(String code);

    void save(AllocationCycle item);

    boolean remove(String code);

    List<AllocationCycle> list();
}
