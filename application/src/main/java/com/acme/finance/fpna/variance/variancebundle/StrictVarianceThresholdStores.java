package com.acme.finance.fpna.variance.variancebundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictVarianceThresholdStores {
    private StrictVarianceThresholdStores() {}

    public static StrictVarianceThresholdStore newMemoryStrictVarianceThresholdStore() {
        return new MemoryStrictVarianceThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictVarianceThresholdStore newCachedStrictVarianceThresholdStore(StrictVarianceThresholdStore inner, int ttl, Clock clock) {
        return new CachedStrictVarianceThresholdStore(
                inner,
                Caches.<StrictVarianceThreshold>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StrictVarianceThreshold> findStrictVarianceThresholds(StrictVarianceThresholdStore store, StrictVarianceThresholdQuery query) {
        return query.apply(store.list());
    }
}
