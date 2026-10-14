package com.acme.finance.leasing.lease.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseEntryStores {
    private LeaseEntryStores() {}

    public static LeaseEntryStore newMemoryLeaseEntryStore() {
        return new MemoryLeaseEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseEntryStore newCachedLeaseEntryStore(LeaseEntryStore inner, int ttl, Clock clock) {
        return new CachedLeaseEntryStore(inner, Caches.<LeaseEntry>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<LeaseEntry> findLeaseEntries(LeaseEntryStore store, LeaseEntryQuery query) {
        return query.apply(store.list());
    }
}
