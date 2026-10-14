package com.acme.finance.investor.allocation.pendingallocationadjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationRecordStores {
    private AllocationRecordStores() {}

    public static AllocationRecordStore newMemoryAllocationRecordStore() {
        return new MemoryAllocationRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationRecordStore newCachedAllocationRecordStore(AllocationRecordStore inner, int ttl, Clock clock) {
        return new CachedAllocationRecordStore(inner, Caches.<AllocationRecord>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<AllocationRecord> findAllocationRecords(AllocationRecordStore store, AllocationRecordQuery query) {
        return query.apply(store.list());
    }
}
