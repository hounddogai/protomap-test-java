package com.acme.finance.investor.distribution.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionCheckpointStores {
    private DistributionCheckpointStores() {}

    public static DistributionCheckpointStore newMemoryDistributionCheckpointStore() {
        return new MemoryDistributionCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionCheckpointStore newCachedDistributionCheckpointStore(DistributionCheckpointStore inner, int ttl, Clock clock) {
        return new CachedDistributionCheckpointStore(
                inner,
                Caches.<DistributionCheckpoint>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<DistributionCheckpoint> findDistributionCheckpoints(DistributionCheckpointStore store, DistributionCheckpointQuery query) {
        return query.apply(store.list());
    }
}
