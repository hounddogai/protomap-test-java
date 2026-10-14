package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyPerformanceObligationPreferenceStores {
    private LegacyPerformanceObligationPreferenceStores() {}

    public static LegacyPerformanceObligationPreferenceStore newMemoryLegacyPerformanceObligationPreferenceStore() {
        return new MemoryLegacyPerformanceObligationPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyPerformanceObligationPreferenceStore newCachedLegacyPerformanceObligationPreferenceStore(LegacyPerformanceObligationPreferenceStore inner, int ttl, Clock clock) {
        return new CachedLegacyPerformanceObligationPreferenceStore(
                inner,
                Caches.<LegacyPerformanceObligationPreference>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LegacyPerformanceObligationPreference> findLegacyPerformanceObligationPreferences(LegacyPerformanceObligationPreferenceStore store, LegacyPerformanceObligationPreferenceQuery query) {
        return query.apply(store.list());
    }
}
