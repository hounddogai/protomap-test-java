package com.acme.finance.credit.limitbreach.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachMetricStores {
    private LimitBreachMetricStores() {}

    public static LimitBreachMetricStore newMemoryLimitBreachMetricStore() {
        return new MemoryLimitBreachMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachMetricStore newCachedLimitBreachMetricStore(LimitBreachMetricStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachMetricStore(inner, Caches.<LimitBreachMetric>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<LimitBreachMetric> findLimitBreachMetrics(LimitBreachMetricStore store, LimitBreachMetricQuery query) {
        return query.apply(store.list());
    }
}
