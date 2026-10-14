package com.acme.finance.spendctl.spendlimit.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitMetricStores {
    private SpendLimitMetricStores() {}

    public static SpendLimitMetricStore newMemorySpendLimitMetricStore() {
        return new MemorySpendLimitMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitMetricStore newCachedSpendLimitMetricStore(SpendLimitMetricStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitMetricStore(inner, Caches.<SpendLimitMetric>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<SpendLimitMetric> findSpendLimitMetrics(SpendLimitMetricStore store, SpendLimitMetricQuery query) {
        return query.apply(store.list());
    }
}
