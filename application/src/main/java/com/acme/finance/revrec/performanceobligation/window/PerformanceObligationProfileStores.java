package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationProfileStores {
    private PerformanceObligationProfileStores() {}

    public static PerformanceObligationProfileStore newMemoryPerformanceObligationProfileStore() {
        return new MemoryPerformanceObligationProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationProfileStore newCachedPerformanceObligationProfileStore(PerformanceObligationProfileStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationProfileStore(
                inner,
                Caches.<PerformanceObligationProfile>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationProfile> findPerformanceObligationProfiles(PerformanceObligationProfileStore store, PerformanceObligationProfileQuery query) {
        return query.apply(store.list());
    }
}
