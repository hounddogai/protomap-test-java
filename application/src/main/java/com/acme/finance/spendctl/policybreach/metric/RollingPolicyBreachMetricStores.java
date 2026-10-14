package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingPolicyBreachMetricStores {
    private RollingPolicyBreachMetricStores() {}

    public static RollingPolicyBreachMetricStore newMemoryRollingPolicyBreachMetricStore() {
        return new MemoryRollingPolicyBreachMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingPolicyBreachMetricStore newCachedRollingPolicyBreachMetricStore(RollingPolicyBreachMetricStore inner, int ttl, Clock clock) {
        return new CachedRollingPolicyBreachMetricStore(
                inner,
                Caches.<RollingPolicyBreachMetric>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RollingPolicyBreachMetric> findRollingPolicyBreachMetrics(RollingPolicyBreachMetricStore store, RollingPolicyBreachMetricQuery query) {
        return query.apply(store.list());
    }
}
