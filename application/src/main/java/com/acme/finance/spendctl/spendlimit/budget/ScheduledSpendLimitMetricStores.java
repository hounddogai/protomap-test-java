package com.acme.finance.spendctl.spendlimit.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledSpendLimitMetricStores {
    private ScheduledSpendLimitMetricStores() {}

    public static ScheduledSpendLimitMetricStore newMemoryScheduledSpendLimitMetricStore() {
        return new MemoryScheduledSpendLimitMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledSpendLimitMetricStore newCachedScheduledSpendLimitMetricStore(ScheduledSpendLimitMetricStore inner, int ttl, Clock clock) {
        return new CachedScheduledSpendLimitMetricStore(
                inner,
                Caches.<ScheduledSpendLimitMetric>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledSpendLimitMetric> findScheduledSpendLimitMetrics(ScheduledSpendLimitMetricStore store, ScheduledSpendLimitMetricQuery query) {
        return query.apply(store.list());
    }
}
