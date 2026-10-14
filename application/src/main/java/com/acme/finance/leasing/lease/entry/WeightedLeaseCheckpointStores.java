package com.acme.finance.leasing.lease.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedLeaseCheckpointStores {
    private WeightedLeaseCheckpointStores() {}

    public static WeightedLeaseCheckpointStore newMemoryWeightedLeaseCheckpointStore() {
        return new MemoryWeightedLeaseCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedLeaseCheckpointStore newCachedWeightedLeaseCheckpointStore(WeightedLeaseCheckpointStore inner, int ttl, Clock clock) {
        return new CachedWeightedLeaseCheckpointStore(
                inner,
                Caches.<WeightedLeaseCheckpoint>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<WeightedLeaseCheckpoint> findWeightedLeaseCheckpoints(WeightedLeaseCheckpointStore store, WeightedLeaseCheckpointQuery query) {
        return query.apply(store.list());
    }
}
