package com.acme.finance.leasing.lease.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseOverrideStores {
    private LeaseOverrideStores() {}

    public static LeaseOverrideStore newMemoryLeaseOverrideStore() {
        return new MemoryLeaseOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseOverrideStore newCachedLeaseOverrideStore(LeaseOverrideStore inner, int ttl, Clock clock) {
        return new CachedLeaseOverrideStore(inner, Caches.<LeaseOverride>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<LeaseOverride> findLeaseOverrides(LeaseOverrideStore store, LeaseOverrideQuery query) {
        return query.apply(store.list());
    }
}
