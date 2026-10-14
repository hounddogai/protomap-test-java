package com.acme.finance.investor.fund.fundmetric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyFundMetricStores {
    private LegacyFundMetricStores() {}

    public static LegacyFundMetricStore newMemoryLegacyFundMetricStore() {
        return new MemoryLegacyFundMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyFundMetricStore newCachedLegacyFundMetricStore(LegacyFundMetricStore inner, int ttl, Clock clock) {
        return new CachedLegacyFundMetricStore(inner, Caches.<LegacyFundMetric>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<LegacyFundMetric> findLegacyFundMetrics(LegacyFundMetricStore store, LegacyFundMetricQuery query) {
        return query.apply(store.list());
    }
}
