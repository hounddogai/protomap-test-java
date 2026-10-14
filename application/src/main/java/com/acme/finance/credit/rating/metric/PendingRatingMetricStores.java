package com.acme.finance.credit.rating.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingRatingMetricStores {
    private PendingRatingMetricStores() {}

    public static PendingRatingMetricStore newMemoryPendingRatingMetricStore() {
        return new MemoryPendingRatingMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingRatingMetricStore newCachedPendingRatingMetricStore(PendingRatingMetricStore inner, int ttl, Clock clock) {
        return new CachedPendingRatingMetricStore(
                inner,
                Caches.<PendingRatingMetric>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PendingRatingMetric> findPendingRatingMetrics(PendingRatingMetricStore store, PendingRatingMetricQuery query) {
        return query.apply(store.list());
    }
}
