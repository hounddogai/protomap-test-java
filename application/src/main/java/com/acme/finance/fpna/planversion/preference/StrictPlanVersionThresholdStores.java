package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictPlanVersionThresholdStores {
    private StrictPlanVersionThresholdStores() {}

    public static StrictPlanVersionThresholdStore newMemoryStrictPlanVersionThresholdStore() {
        return new MemoryStrictPlanVersionThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictPlanVersionThresholdStore newCachedStrictPlanVersionThresholdStore(StrictPlanVersionThresholdStore inner, int ttl, Clock clock) {
        return new CachedStrictPlanVersionThresholdStore(
                inner,
                Caches.<StrictPlanVersionThreshold>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StrictPlanVersionThreshold> findStrictPlanVersionThresholds(StrictPlanVersionThresholdStore store, StrictPlanVersionThresholdQuery query) {
        return query.apply(store.list());
    }
}
