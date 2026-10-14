package com.acme.finance.cashmgmt.cashposition.preference;

import java.util.List;
import java.util.Optional;

/** Keeps batched cash position allocations by code. */
public interface BatchedCashPositionAllocationStore {
    Optional<BatchedCashPositionAllocation> find(String code);

    void save(BatchedCashPositionAllocation item);

    boolean remove(String code);

    List<BatchedCashPositionAllocation> list();
}
