package com.acme.finance.fpna.allocation.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps allocation estimates by code. */
public interface AllocationEstimateStore {
    Optional<AllocationEstimate> find(String code);

    void save(AllocationEstimate item);

    boolean remove(String code);

    List<AllocationEstimate> list();
}
