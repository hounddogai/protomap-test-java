package com.acme.finance.cashmgmt.pool.quota;

import java.util.List;
import java.util.Optional;

/** Keeps pool batches by code. */
public interface PoolBatchStore {
    Optional<PoolBatch> find(String code);

    void save(PoolBatch item);

    boolean remove(String code);

    List<PoolBatch> list();
}
