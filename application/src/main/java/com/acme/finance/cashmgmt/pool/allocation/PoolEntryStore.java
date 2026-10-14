package com.acme.finance.cashmgmt.pool.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps pool entries by code. */
public interface PoolEntryStore {
    Optional<PoolEntry> find(String code);

    void save(PoolEntry item);

    boolean remove(String code);

    List<PoolEntry> list();
}
