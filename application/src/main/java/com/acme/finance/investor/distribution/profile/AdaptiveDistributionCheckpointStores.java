package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveDistributionCheckpointStores {
    private AdaptiveDistributionCheckpointStores() {}

    public static AdaptiveDistributionCheckpointStore newMemoryAdaptiveDistributionCheckpointStore() {
        return new MemoryAdaptiveDistributionCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveDistributionCheckpointStore newCachedAdaptiveDistributionCheckpointStore(AdaptiveDistributionCheckpointStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveDistributionCheckpointStore(
                inner,
                Caches.<AdaptiveDistributionCheckpoint>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveDistributionCheckpoint> findAdaptiveDistributionCheckpoints(AdaptiveDistributionCheckpointStore store, AdaptiveDistributionCheckpointQuery query) {
        return query.apply(store.list());
    }
}
