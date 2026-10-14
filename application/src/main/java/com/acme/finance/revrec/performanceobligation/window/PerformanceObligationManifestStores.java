package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationManifestStores {
    private PerformanceObligationManifestStores() {}

    public static PerformanceObligationManifestStore newMemoryPerformanceObligationManifestStore() {
        return new MemoryPerformanceObligationManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationManifestStore newCachedPerformanceObligationManifestStore(PerformanceObligationManifestStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationManifestStore(
                inner,
                Caches.<PerformanceObligationManifest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationManifest> findPerformanceObligationManifests(PerformanceObligationManifestStore store, PerformanceObligationManifestQuery query) {
        return query.apply(store.list());
    }
}
