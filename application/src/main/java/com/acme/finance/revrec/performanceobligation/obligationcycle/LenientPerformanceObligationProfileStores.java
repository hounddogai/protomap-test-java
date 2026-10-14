package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientPerformanceObligationProfileStores {
    private LenientPerformanceObligationProfileStores() {}

    public static LenientPerformanceObligationProfileStore newMemoryLenientPerformanceObligationProfileStore() {
        return new MemoryLenientPerformanceObligationProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientPerformanceObligationProfileStore newCachedLenientPerformanceObligationProfileStore(LenientPerformanceObligationProfileStore inner, int ttl, Clock clock) {
        return new CachedLenientPerformanceObligationProfileStore(
                inner,
                Caches.<LenientPerformanceObligationProfile>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LenientPerformanceObligationProfile> findLenientPerformanceObligationProfiles(LenientPerformanceObligationProfileStore store, LenientPerformanceObligationProfileQuery query) {
        return query.apply(store.list());
    }
}
