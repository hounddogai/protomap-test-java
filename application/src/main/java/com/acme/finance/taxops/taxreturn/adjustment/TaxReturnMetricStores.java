package com.acme.finance.taxops.taxreturn.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnMetricStores {
    private TaxReturnMetricStores() {}

    public static TaxReturnMetricStore newMemoryTaxReturnMetricStore() {
        return new MemoryTaxReturnMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnMetricStore newCachedTaxReturnMetricStore(TaxReturnMetricStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnMetricStore(inner, Caches.<TaxReturnMetric>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TaxReturnMetric> findTaxReturnMetrics(TaxReturnMetricStore store, TaxReturnMetricQuery query) {
        return query.apply(store.list());
    }
}
