package com.acme.finance.fpna.variance.metric;

import java.util.List;
import java.util.Optional;

/** Keeps variance allocations by code. */
public interface VarianceAllocationStore {
    Optional<VarianceAllocation> find(String code);

    void save(VarianceAllocation item);

    boolean remove(String code);

    List<VarianceAllocation> list();
}
