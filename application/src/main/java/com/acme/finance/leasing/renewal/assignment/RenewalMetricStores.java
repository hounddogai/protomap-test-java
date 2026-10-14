package com.acme.finance.leasing.renewal.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalMetricStores {
    private RenewalMetricStores() {}

    public static RenewalMetricStore newMemoryRenewalMetricStore() {
        return new MemoryRenewalMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalMetricStore newCachedRenewalMetricStore(RenewalMetricStore inner, int ttl, Clock clock) {
        return new CachedRenewalMetricStore(inner, Caches.<RenewalMetric>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<RenewalMetric> findRenewalMetrics(RenewalMetricStore store, RenewalMetricQuery query) {
        return query.apply(store.list());
    }
}
