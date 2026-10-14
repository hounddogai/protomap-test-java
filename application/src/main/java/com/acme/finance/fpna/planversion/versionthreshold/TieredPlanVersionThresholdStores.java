package com.acme.finance.fpna.planversion.versionthreshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredPlanVersionThresholdStores {
    private TieredPlanVersionThresholdStores() {}

    public static TieredPlanVersionThresholdStore newMemoryTieredPlanVersionThresholdStore() {
        return new MemoryTieredPlanVersionThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredPlanVersionThresholdStore newCachedTieredPlanVersionThresholdStore(TieredPlanVersionThresholdStore inner, int ttl, Clock clock) {
        return new CachedTieredPlanVersionThresholdStore(
                inner,
                Caches.<TieredPlanVersionThreshold>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<TieredPlanVersionThreshold> findTieredPlanVersionThresholds(TieredPlanVersionThresholdStore store, TieredPlanVersionThresholdQuery query) {
        return query.apply(store.list());
    }
}
