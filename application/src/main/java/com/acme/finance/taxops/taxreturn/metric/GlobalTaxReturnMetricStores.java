package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalTaxReturnMetricStores {
    private GlobalTaxReturnMetricStores() {}

    public static GlobalTaxReturnMetricStore newMemoryGlobalTaxReturnMetricStore() {
        return new MemoryGlobalTaxReturnMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalTaxReturnMetricStore newCachedGlobalTaxReturnMetricStore(GlobalTaxReturnMetricStore inner, int ttl, Clock clock) {
        return new CachedGlobalTaxReturnMetricStore(
                inner,
                Caches.<GlobalTaxReturnMetric>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<GlobalTaxReturnMetric> findGlobalTaxReturnMetrics(GlobalTaxReturnMetricStore store, GlobalTaxReturnMetricQuery query) {
        return query.apply(store.list());
    }
}
