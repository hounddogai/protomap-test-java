package com.acme.finance.leasing.lease.leaserollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseCycleStores {
    private LeaseCycleStores() {}

    public static LeaseCycleStore newMemoryLeaseCycleStore() {
        return new MemoryLeaseCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseCycleStore newCachedLeaseCycleStore(LeaseCycleStore inner, int ttl, Clock clock) {
        return new CachedLeaseCycleStore(inner, Caches.<LeaseCycle>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<LeaseCycle> findLeaseCycles(LeaseCycleStore store, LeaseCycleQuery query) {
        return query.apply(store.list());
    }
}
