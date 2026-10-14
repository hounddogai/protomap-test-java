package com.acme.finance.fpna.variance.variancethreshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledVarianceThresholdStores {
    private ScheduledVarianceThresholdStores() {}

    public static ScheduledVarianceThresholdStore newMemoryScheduledVarianceThresholdStore() {
        return new MemoryScheduledVarianceThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledVarianceThresholdStore newCachedScheduledVarianceThresholdStore(ScheduledVarianceThresholdStore inner, int ttl, Clock clock) {
        return new CachedScheduledVarianceThresholdStore(
                inner,
                Caches.<ScheduledVarianceThreshold>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledVarianceThreshold> findScheduledVarianceThresholds(ScheduledVarianceThresholdStore store, ScheduledVarianceThresholdQuery query) {
        return query.apply(store.list());
    }
}
