package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationEntryStores {
    private AllocationEntryStores() {}

    public static AllocationEntryStore newMemoryAllocationEntryStore() {
        return new MemoryAllocationEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationEntryStore newCachedAllocationEntryStore(AllocationEntryStore inner, int ttl, Clock clock) {
        return new CachedAllocationEntryStore(inner, Caches.<AllocationEntry>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<AllocationEntry> findAllocationEntries(AllocationEntryStore store, AllocationEntryQuery query) {
        return query.apply(store.list());
    }
}
