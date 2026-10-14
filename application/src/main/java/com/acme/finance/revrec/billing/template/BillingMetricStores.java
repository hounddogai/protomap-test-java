package com.acme.finance.revrec.billing.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingMetricStores {
    private BillingMetricStores() {}

    public static BillingMetricStore newMemoryBillingMetricStore() {
        return new MemoryBillingMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingMetricStore newCachedBillingMetricStore(BillingMetricStore inner, int ttl, Clock clock) {
        return new CachedBillingMetricStore(inner, Caches.<BillingMetric>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<BillingMetric> findBillingMetrics(BillingMetricStore store, BillingMetricQuery query) {
        return query.apply(store.list());
    }
}
