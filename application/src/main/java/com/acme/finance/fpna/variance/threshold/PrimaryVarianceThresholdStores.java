package com.acme.finance.fpna.variance.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryVarianceThresholdStores {
    private PrimaryVarianceThresholdStores() {}

    public static PrimaryVarianceThresholdStore newMemoryPrimaryVarianceThresholdStore() {
        return new MemoryPrimaryVarianceThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryVarianceThresholdStore newCachedPrimaryVarianceThresholdStore(PrimaryVarianceThresholdStore inner, int ttl, Clock clock) {
        return new CachedPrimaryVarianceThresholdStore(
                inner,
                Caches.<PrimaryVarianceThreshold>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryVarianceThreshold> findPrimaryVarianceThresholds(PrimaryVarianceThresholdStore store, PrimaryVarianceThresholdQuery query) {
        return query.apply(store.list());
    }
}
