package com.acme.finance.taxops.withholding.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingMetricStores {
    private WithholdingMetricStores() {}

    public static WithholdingMetricStore newMemoryWithholdingMetricStore() {
        return new MemoryWithholdingMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingMetricStore newCachedWithholdingMetricStore(WithholdingMetricStore inner, int ttl, Clock clock) {
        return new CachedWithholdingMetricStore(inner, Caches.<WithholdingMetric>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<WithholdingMetric> findWithholdingMetrics(WithholdingMetricStore store, WithholdingMetricQuery query) {
        return query.apply(store.list());
    }
}
