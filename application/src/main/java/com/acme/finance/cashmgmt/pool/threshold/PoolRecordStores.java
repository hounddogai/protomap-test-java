package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolRecordStores {
    private PoolRecordStores() {}

    public static PoolRecordStore newMemoryPoolRecordStore() {
        return new MemoryPoolRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolRecordStore newCachedPoolRecordStore(PoolRecordStore inner, int ttl, Clock clock) {
        return new CachedPoolRecordStore(inner, Caches.<PoolRecord>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<PoolRecord> findPoolRecords(PoolRecordStore store, PoolRecordQuery query) {
        return query.apply(store.list());
    }
}
