package com.acme.finance.leasing.lease.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseRecordStores {
    private LeaseRecordStores() {}

    public static LeaseRecordStore newMemoryLeaseRecordStore() {
        return new MemoryLeaseRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseRecordStore newCachedLeaseRecordStore(LeaseRecordStore inner, int ttl, Clock clock) {
        return new CachedLeaseRecordStore(inner, Caches.<LeaseRecord>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<LeaseRecord> findLeaseRecords(LeaseRecordStore store, LeaseRecordQuery query) {
        return query.apply(store.list());
    }
}
