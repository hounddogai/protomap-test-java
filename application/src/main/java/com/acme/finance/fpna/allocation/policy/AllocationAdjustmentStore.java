package com.acme.finance.fpna.allocation.policy;

import java.util.List;
import java.util.Optional;

/** Keeps allocation adjustments by code. */
public interface AllocationAdjustmentStore {
    Optional<AllocationAdjustment> find(String code);

    void save(AllocationAdjustment item);

    boolean remove(String code);

    List<AllocationAdjustment> list();
}
