package com.acme.finance.leasing.lease.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseEstimateStores {
    private LeaseEstimateStores() {}

    public static LeaseEstimateStore newMemoryLeaseEstimateStore() {
        return new MemoryLeaseEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseEstimateStore newCachedLeaseEstimateStore(LeaseEstimateStore inner, int ttl, Clock clock) {
        return new CachedLeaseEstimateStore(inner, Caches.<LeaseEstimate>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<LeaseEstimate> findLeaseEstimates(LeaseEstimateStore store, LeaseEstimateQuery query) {
        return query.apply(store.list());
    }
}
