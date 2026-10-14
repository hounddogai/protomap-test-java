package com.acme.finance.cashmgmt.pool.audit;

import java.util.List;
import java.util.Optional;

/** Keeps legacy pool entries by code. */
public interface LegacyPoolEntryStore {
    Optional<LegacyPoolEntry> find(String code);

    void save(LegacyPoolEntry item);

    boolean remove(String code);

    List<LegacyPoolEntry> list();
}
