package com.acme.finance.credit.collateral.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingCollateralThresholdStores {
    private PendingCollateralThresholdStores() {}

    public static PendingCollateralThresholdStore newMemoryPendingCollateralThresholdStore() {
        return new MemoryPendingCollateralThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingCollateralThresholdStore newCachedPendingCollateralThresholdStore(PendingCollateralThresholdStore inner, int ttl, Clock clock) {
        return new CachedPendingCollateralThresholdStore(
                inner,
                Caches.<PendingCollateralThreshold>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PendingCollateralThreshold> findPendingCollateralThresholds(PendingCollateralThresholdStore store, PendingCollateralThresholdQuery query) {
        return query.apply(store.list());
    }
}
