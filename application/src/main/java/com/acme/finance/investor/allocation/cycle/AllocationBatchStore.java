package com.acme.finance.investor.allocation.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps allocation batches by code. */
public interface AllocationBatchStore {
    Optional<AllocationBatch> find(String code);

    void save(AllocationBatch item);

    boolean remove(String code);

    List<AllocationBatch> list();
}
