package com.acme.finance.leasing.lease.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseWindowStores {
    private LeaseWindowStores() {}

    public static LeaseWindowStore newMemoryLeaseWindowStore() {
        return new MemoryLeaseWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseWindowStore newCachedLeaseWindowStore(LeaseWindowStore inner, int ttl, Clock clock) {
        return new CachedLeaseWindowStore(inner, Caches.<LeaseWindow>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<LeaseWindow> findLeaseWindows(LeaseWindowStore store, LeaseWindowQuery query) {
        return query.apply(store.list());
    }
}
