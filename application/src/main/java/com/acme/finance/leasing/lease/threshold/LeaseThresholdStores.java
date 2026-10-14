package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseThresholdStores {
    private LeaseThresholdStores() {}

    public static LeaseThresholdStore newMemoryLeaseThresholdStore() {
        return new MemoryLeaseThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseThresholdStore newCachedLeaseThresholdStore(LeaseThresholdStore inner, int ttl, Clock clock) {
        return new CachedLeaseThresholdStore(inner, Caches.<LeaseThreshold>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<LeaseThreshold> findLeaseThresholds(LeaseThresholdStore store, LeaseThresholdQuery query) {
        return query.apply(store.list());
    }
}
