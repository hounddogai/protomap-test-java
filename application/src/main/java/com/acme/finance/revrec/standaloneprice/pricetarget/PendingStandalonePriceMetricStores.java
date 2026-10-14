package com.acme.finance.revrec.standaloneprice.pricetarget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingStandalonePriceMetricStores {
    private PendingStandalonePriceMetricStores() {}

    public static PendingStandalonePriceMetricStore newMemoryPendingStandalonePriceMetricStore() {
        return new MemoryPendingStandalonePriceMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingStandalonePriceMetricStore newCachedPendingStandalonePriceMetricStore(PendingStandalonePriceMetricStore inner, int ttl, Clock clock) {
        return new CachedPendingStandalonePriceMetricStore(
                inner,
                Caches.<PendingStandalonePriceMetric>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingStandalonePriceMetric> findPendingStandalonePriceMetrics(PendingStandalonePriceMetricStore store, PendingStandalonePriceMetricQuery query) {
        return query.apply(store.list());
    }
}
