package com.acme.finance.cashmgmt.sweep.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps sweep allocations by code. */
public interface SweepAllocationStore {
    Optional<SweepAllocation> find(String code);

    void save(SweepAllocation item);

    boolean remove(String code);

    List<SweepAllocation> list();
}
