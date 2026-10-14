package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralMetricStores {
    private DeferralMetricStores() {}

    public static DeferralMetricStore newMemoryDeferralMetricStore() {
        return new MemoryDeferralMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralMetricStore newCachedDeferralMetricStore(DeferralMetricStore inner, int ttl, Clock clock) {
        return new CachedDeferralMetricStore(inner, Caches.<DeferralMetric>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<DeferralMetric> findDeferralMetrics(DeferralMetricStore store, DeferralMetricQuery query) {
        return query.apply(store.list());
    }
}
