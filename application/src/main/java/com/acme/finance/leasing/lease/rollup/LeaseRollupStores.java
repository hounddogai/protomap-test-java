package com.acme.finance.leasing.lease.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseRollupStores {
    private LeaseRollupStores() {}

    public static LeaseRollupStore newMemoryLeaseRollupStore() {
        return new MemoryLeaseRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseRollupStore newCachedLeaseRollupStore(LeaseRollupStore inner, int ttl, Clock clock) {
        return new CachedLeaseRollupStore(inner, Caches.<LeaseRollup>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<LeaseRollup> findLeaseRollups(LeaseRollupStore store, LeaseRollupQuery query) {
        return query.apply(store.list());
    }
}
