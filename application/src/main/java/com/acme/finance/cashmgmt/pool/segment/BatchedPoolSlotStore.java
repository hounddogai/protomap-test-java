package com.acme.finance.cashmgmt.pool.segment;

import java.util.List;
import java.util.Optional;

/** Keeps batched pool slots by code. */
public interface BatchedPoolSlotStore {
    Optional<BatchedPoolSlot> find(String code);

    void save(BatchedPoolSlot item);

    boolean remove(String code);

    List<BatchedPoolSlot> list();
}
