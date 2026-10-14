package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedPlanVersionVarianceStores {
    private CappedPlanVersionVarianceStores() {}

    public static CappedPlanVersionVarianceStore newMemoryCappedPlanVersionVarianceStore() {
        return new MemoryCappedPlanVersionVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedPlanVersionVarianceStore newCachedCappedPlanVersionVarianceStore(CappedPlanVersionVarianceStore inner, int ttl, Clock clock) {
        return new CachedCappedPlanVersionVarianceStore(
                inner,
                Caches.<CappedPlanVersionVariance>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<CappedPlanVersionVariance> findCappedPlanVersionVariances(CappedPlanVersionVarianceStore store, CappedPlanVersionVarianceQuery query) {
        return query.apply(store.list());
    }
}
