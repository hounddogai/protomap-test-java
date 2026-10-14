package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.List;
import java.util.Optional;

/** Keeps rolling sweep allocations by code. */
public interface RollingSweepAllocationStore {
    Optional<RollingSweepAllocation> find(String code);

    void save(RollingSweepAllocation item);

    boolean remove(String code);

    List<RollingSweepAllocation> list();
}
