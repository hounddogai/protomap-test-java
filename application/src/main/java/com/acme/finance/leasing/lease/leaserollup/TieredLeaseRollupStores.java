package com.acme.finance.leasing.lease.leaserollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredLeaseRollupStores {
    private TieredLeaseRollupStores() {}

    public static TieredLeaseRollupStore newMemoryTieredLeaseRollupStore() {
        return new MemoryTieredLeaseRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredLeaseRollupStore newCachedTieredLeaseRollupStore(TieredLeaseRollupStore inner, int ttl, Clock clock) {
        return new CachedTieredLeaseRollupStore(inner, Caches.<TieredLeaseRollup>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<TieredLeaseRollup> findTieredLeaseRollups(TieredLeaseRollupStore store, TieredLeaseRollupQuery query) {
        return query.apply(store.list());
    }
}
