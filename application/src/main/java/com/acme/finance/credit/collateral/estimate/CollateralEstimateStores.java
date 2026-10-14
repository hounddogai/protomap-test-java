package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CollateralEstimateStores {
    private CollateralEstimateStores() {}

    public static CollateralEstimateStore newMemoryCollateralEstimateStore() {
        return new MemoryCollateralEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static CollateralEstimateStore newCachedCollateralEstimateStore(CollateralEstimateStore inner, int ttl, Clock clock) {
        return new CachedCollateralEstimateStore(inner, Caches.<CollateralEstimate>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CollateralEstimate> findCollateralEstimates(CollateralEstimateStore store, CollateralEstimateQuery query) {
        return query.apply(store.list());
    }
}
