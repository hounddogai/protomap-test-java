package com.acme.finance.investor.distribution.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps distribution allocations by code. */
public interface DistributionAllocationStore {
    Optional<DistributionAllocation> find(String code);

    void save(DistributionAllocation item);

    boolean remove(String code);

    List<DistributionAllocation> list();
}
