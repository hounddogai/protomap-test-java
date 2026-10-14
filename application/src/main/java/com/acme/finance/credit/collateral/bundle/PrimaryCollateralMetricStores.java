package com.acme.finance.credit.collateral.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryCollateralMetricStores {
    private PrimaryCollateralMetricStores() {}

    public static PrimaryCollateralMetricStore newMemoryPrimaryCollateralMetricStore() {
        return new MemoryPrimaryCollateralMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryCollateralMetricStore newCachedPrimaryCollateralMetricStore(PrimaryCollateralMetricStore inner, int ttl, Clock clock) {
        return new CachedPrimaryCollateralMetricStore(
                inner,
                Caches.<PrimaryCollateralMetric>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryCollateralMetric> findPrimaryCollateralMetrics(PrimaryCollateralMetricStore store, PrimaryCollateralMetricQuery query) {
        return query.apply(store.list());
    }
}
