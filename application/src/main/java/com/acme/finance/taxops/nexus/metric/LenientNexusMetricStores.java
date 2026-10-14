package com.acme.finance.taxops.nexus.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientNexusMetricStores {
    private LenientNexusMetricStores() {}

    public static LenientNexusMetricStore newMemoryLenientNexusMetricStore() {
        return new MemoryLenientNexusMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientNexusMetricStore newCachedLenientNexusMetricStore(LenientNexusMetricStore inner, int ttl, Clock clock) {
        return new CachedLenientNexusMetricStore(inner, Caches.<LenientNexusMetric>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<LenientNexusMetric> findLenientNexusMetrics(LenientNexusMetricStore store, LenientNexusMetricQuery query) {
        return query.apply(store.list());
    }
}
