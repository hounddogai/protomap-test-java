package com.acme.finance.cashmgmt.pool.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps pool records by code. */
public interface PoolRecordStore {
    Optional<PoolRecord> find(String code);

    void save(PoolRecord item);

    boolean remove(String code);

    List<PoolRecord> list();
}
