package com.acme.finance.leasing.lease.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseMetricStores {
    private LeaseMetricStores() {}

    public static LeaseMetricStore newMemoryLeaseMetricStore() {
        return new MemoryLeaseMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseMetricStore newCachedLeaseMetricStore(LeaseMetricStore inner, int ttl, Clock clock) {
        return new CachedLeaseMetricStore(inner, Caches.<LeaseMetric>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<LeaseMetric> findLeaseMetrics(LeaseMetricStore store, LeaseMetricQuery query) {
        return query.apply(store.list());
    }
}
