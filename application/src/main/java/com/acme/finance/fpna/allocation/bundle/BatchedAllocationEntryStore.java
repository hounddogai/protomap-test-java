package com.acme.finance.fpna.allocation.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps batched allocation entries by code. */
public interface BatchedAllocationEntryStore {
    Optional<BatchedAllocationEntry> find(String code);

    void save(BatchedAllocationEntry item);

    boolean remove(String code);

    List<BatchedAllocationEntry> list();
}
