package com.acme.finance.revrec.performanceobligation.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationPreferenceStores {
    private PerformanceObligationPreferenceStores() {}

    public static PerformanceObligationPreferenceStore newMemoryPerformanceObligationPreferenceStore() {
        return new MemoryPerformanceObligationPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationPreferenceStore newCachedPerformanceObligationPreferenceStore(PerformanceObligationPreferenceStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationPreferenceStore(
                inner,
                Caches.<PerformanceObligationPreference>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationPreference> findPerformanceObligationPreferences(PerformanceObligationPreferenceStore store, PerformanceObligationPreferenceQuery query) {
        return query.apply(store.list());
    }
}
