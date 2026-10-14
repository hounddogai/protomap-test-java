package com.acme.finance.investor.distribution.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionThresholdStores {
    private DistributionThresholdStores() {}

    public static DistributionThresholdStore newMemoryDistributionThresholdStore() {
        return new MemoryDistributionThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionThresholdStore newCachedDistributionThresholdStore(DistributionThresholdStore inner, int ttl, Clock clock) {
        return new CachedDistributionThresholdStore(
                inner,
                Caches.<DistributionThreshold>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<DistributionThreshold> findDistributionThresholds(DistributionThresholdStore store, DistributionThresholdQuery query) {
        return query.apply(store.list());
    }
}
