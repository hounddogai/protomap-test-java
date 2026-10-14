package com.acme.finance.revrec.billing.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientBillingMetricStores {
    private LenientBillingMetricStores() {}

    public static LenientBillingMetricStore newMemoryLenientBillingMetricStore() {
        return new MemoryLenientBillingMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientBillingMetricStore newCachedLenientBillingMetricStore(LenientBillingMetricStore inner, int ttl, Clock clock) {
        return new CachedLenientBillingMetricStore(
                inner,
                Caches.<LenientBillingMetric>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LenientBillingMetric> findLenientBillingMetrics(LenientBillingMetricStore store, LenientBillingMetricQuery query) {
        return query.apply(store.list());
    }
}
