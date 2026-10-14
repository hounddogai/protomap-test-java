package com.acme.finance.credit.collateral.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CollateralVarianceStores {
    private CollateralVarianceStores() {}

    public static CollateralVarianceStore newMemoryCollateralVarianceStore() {
        return new MemoryCollateralVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static CollateralVarianceStore newCachedCollateralVarianceStore(CollateralVarianceStore inner, int ttl, Clock clock) {
        return new CachedCollateralVarianceStore(inner, Caches.<CollateralVariance>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CollateralVariance> findCollateralVariances(CollateralVarianceStore store, CollateralVarianceQuery query) {
        return query.apply(store.list());
    }
}
