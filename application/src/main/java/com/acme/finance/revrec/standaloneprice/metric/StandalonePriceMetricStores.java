package com.acme.finance.revrec.standaloneprice.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StandalonePriceMetricStores {
    private StandalonePriceMetricStores() {}

    public static StandalonePriceMetricStore newMemoryStandalonePriceMetricStore() {
        return new MemoryStandalonePriceMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static StandalonePriceMetricStore newCachedStandalonePriceMetricStore(StandalonePriceMetricStore inner, int ttl, Clock clock) {
        return new CachedStandalonePriceMetricStore(
                inner,
                Caches.<StandalonePriceMetric>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StandalonePriceMetric> findStandalonePriceMetrics(StandalonePriceMetricStore store, StandalonePriceMetricQuery query) {
        return query.apply(store.list());
    }
}
