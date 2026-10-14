package com.acme.finance.fpna.variance.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceThresholdStores {
    private VarianceThresholdStores() {}

    public static VarianceThresholdStore newMemoryVarianceThresholdStore() {
        return new MemoryVarianceThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceThresholdStore newCachedVarianceThresholdStore(VarianceThresholdStore inner, int ttl, Clock clock) {
        return new CachedVarianceThresholdStore(inner, Caches.<VarianceThreshold>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<VarianceThreshold> findVarianceThresholds(VarianceThresholdStore store, VarianceThresholdQuery query) {
        return query.apply(store.list());
    }
}
