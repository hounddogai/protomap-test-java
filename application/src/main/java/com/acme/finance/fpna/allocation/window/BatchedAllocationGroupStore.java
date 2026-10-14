package com.acme.finance.fpna.allocation.window;

import java.util.List;
import java.util.Optional;

/** Keeps batched allocation groups by code. */
public interface BatchedAllocationGroupStore {
    Optional<BatchedAllocationGroup> find(String code);

    void save(BatchedAllocationGroup item);

    boolean remove(String code);

    List<BatchedAllocationGroup> list();
}
