package com.acme.finance.leasing.lease.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseBaselineStores {
    private LeaseBaselineStores() {}

    public static LeaseBaselineStore newMemoryLeaseBaselineStore() {
        return new MemoryLeaseBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseBaselineStore newCachedLeaseBaselineStore(LeaseBaselineStore inner, int ttl, Clock clock) {
        return new CachedLeaseBaselineStore(inner, Caches.<LeaseBaseline>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<LeaseBaseline> findLeaseBaselines(LeaseBaselineStore store, LeaseBaselineQuery query) {
        return query.apply(store.list());
    }
}
