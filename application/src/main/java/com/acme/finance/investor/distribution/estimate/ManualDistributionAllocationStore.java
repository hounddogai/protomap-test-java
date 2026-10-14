package com.acme.finance.investor.distribution.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps manual distribution allocations by code. */
public interface ManualDistributionAllocationStore {
    Optional<ManualDistributionAllocation> find(String code);

    void save(ManualDistributionAllocation item);

    boolean remove(String code);

    List<ManualDistributionAllocation> list();
}
