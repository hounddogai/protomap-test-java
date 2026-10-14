package com.acme.finance.spendctl.spendlimit.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalSpendLimitMetricStores {
    private GlobalSpendLimitMetricStores() {}

    public static GlobalSpendLimitMetricStore newMemoryGlobalSpendLimitMetricStore() {
        return new MemoryGlobalSpendLimitMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalSpendLimitMetricStore newCachedGlobalSpendLimitMetricStore(GlobalSpendLimitMetricStore inner, int ttl, Clock clock) {
        return new CachedGlobalSpendLimitMetricStore(
                inner,
                Caches.<GlobalSpendLimitMetric>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<GlobalSpendLimitMetric> findGlobalSpendLimitMetrics(GlobalSpendLimitMetricStore store, GlobalSpendLimitMetricQuery query) {
        return query.apply(store.list());
    }
}
