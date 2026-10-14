package com.acme.finance.investor.allocation.pendingallocationadjustment;

import java.util.List;
import java.util.Optional;

/** Keeps capped allocation adjustments by code. */
public interface CappedAllocationAdjustmentStore {
    Optional<CappedAllocationAdjustment> find(String code);

    void save(CappedAllocationAdjustment item);

    boolean remove(String code);

    List<CappedAllocationAdjustment> list();
}
