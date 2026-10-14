package com.acme.finance.credit.collateral.collateralthreshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackCollateralThresholdStores {
    private FallbackCollateralThresholdStores() {}

    public static FallbackCollateralThresholdStore newMemoryFallbackCollateralThresholdStore() {
        return new MemoryFallbackCollateralThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackCollateralThresholdStore newCachedFallbackCollateralThresholdStore(FallbackCollateralThresholdStore inner, int ttl, Clock clock) {
        return new CachedFallbackCollateralThresholdStore(
                inner,
                Caches.<FallbackCollateralThreshold>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<FallbackCollateralThreshold> findFallbackCollateralThresholds(FallbackCollateralThresholdStore store, FallbackCollateralThresholdQuery query) {
        return query.apply(store.list());
    }
}
