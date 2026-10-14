package com.acme.finance.credit.collateral.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CollateralMetricStores {
    private CollateralMetricStores() {}

    public static CollateralMetricStore newMemoryCollateralMetricStore() {
        return new MemoryCollateralMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static CollateralMetricStore newCachedCollateralMetricStore(CollateralMetricStore inner, int ttl, Clock clock) {
        return new CachedCollateralMetricStore(inner, Caches.<CollateralMetric>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CollateralMetric> findCollateralMetrics(CollateralMetricStore store, CollateralMetricQuery query) {
        return query.apply(store.list());
    }
}
