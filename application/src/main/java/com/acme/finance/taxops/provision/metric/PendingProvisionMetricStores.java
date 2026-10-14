package com.acme.finance.taxops.provision.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingProvisionMetricStores {
    private PendingProvisionMetricStores() {}

    public static PendingProvisionMetricStore newMemoryPendingProvisionMetricStore() {
        return new MemoryPendingProvisionMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingProvisionMetricStore newCachedPendingProvisionMetricStore(PendingProvisionMetricStore inner, int ttl, Clock clock) {
        return new CachedPendingProvisionMetricStore(
                inner,
                Caches.<PendingProvisionMetric>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PendingProvisionMetric> findPendingProvisionMetrics(PendingProvisionMetricStore store, PendingProvisionMetricQuery query) {
        return query.apply(store.list());
    }
}
