package com.acme.finance.revrec.performanceobligation.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation allocations by code. */
public interface PerformanceObligationAllocationStore {
    Optional<PerformanceObligationAllocation> find(String code);

    void save(PerformanceObligationAllocation item);

    boolean remove(String code);

    List<PerformanceObligationAllocation> list();
}
