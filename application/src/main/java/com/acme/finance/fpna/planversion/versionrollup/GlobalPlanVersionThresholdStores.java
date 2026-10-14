package com.acme.finance.fpna.planversion.versionrollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalPlanVersionThresholdStores {
    private GlobalPlanVersionThresholdStores() {}

    public static GlobalPlanVersionThresholdStore newMemoryGlobalPlanVersionThresholdStore() {
        return new MemoryGlobalPlanVersionThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalPlanVersionThresholdStore newCachedGlobalPlanVersionThresholdStore(GlobalPlanVersionThresholdStore inner, int ttl, Clock clock) {
        return new CachedGlobalPlanVersionThresholdStore(
                inner,
                Caches.<GlobalPlanVersionThreshold>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<GlobalPlanVersionThreshold> findGlobalPlanVersionThresholds(GlobalPlanVersionThresholdStore store, GlobalPlanVersionThresholdQuery query) {
        return query.apply(store.list());
    }
}
