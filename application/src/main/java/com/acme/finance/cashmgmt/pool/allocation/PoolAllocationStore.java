package com.acme.finance.cashmgmt.pool.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps pool allocations by code. */
public interface PoolAllocationStore {
    Optional<PoolAllocation> find(String code);

    void save(PoolAllocation item);

    boolean remove(String code);

    List<PoolAllocation> list();
}
