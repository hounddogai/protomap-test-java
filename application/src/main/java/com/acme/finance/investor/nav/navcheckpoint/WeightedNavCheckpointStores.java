package com.acme.finance.investor.nav.navcheckpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedNavCheckpointStores {
    private WeightedNavCheckpointStores() {}

    public static WeightedNavCheckpointStore newMemoryWeightedNavCheckpointStore() {
        return new MemoryWeightedNavCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedNavCheckpointStore newCachedWeightedNavCheckpointStore(WeightedNavCheckpointStore inner, int ttl, Clock clock) {
        return new CachedWeightedNavCheckpointStore(
                inner,
                Caches.<WeightedNavCheckpoint>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<WeightedNavCheckpoint> findWeightedNavCheckpoints(WeightedNavCheckpointStore store, WeightedNavCheckpointQuery query) {
        return query.apply(store.list());
    }
}
