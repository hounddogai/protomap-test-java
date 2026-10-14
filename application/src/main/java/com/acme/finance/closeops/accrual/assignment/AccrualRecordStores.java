package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualRecordStores {
    private AccrualRecordStores() {}

    public static AccrualRecordStore newMemoryAccrualRecordStore() {
        return new MemoryAccrualRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualRecordStore newCachedAccrualRecordStore(AccrualRecordStore inner, int ttl, Clock clock) {
        return new CachedAccrualRecordStore(inner, Caches.<AccrualRecord>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<AccrualRecord> findAccrualRecords(AccrualRecordStore store, AccrualRecordQuery query) {
        return query.apply(store.list());
    }
}
