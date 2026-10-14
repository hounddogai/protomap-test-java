package com.acme.finance.cashmgmt.sweep.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepCheckpointStores {
    private SweepCheckpointStores() {}

    public static SweepCheckpointStore newMemorySweepCheckpointStore() {
        return new MemorySweepCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepCheckpointStore newCachedSweepCheckpointStore(SweepCheckpointStore inner, int ttl, Clock clock) {
        return new CachedSweepCheckpointStore(inner, Caches.<SweepCheckpoint>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<SweepCheckpoint> findSweepCheckpoints(SweepCheckpointStore store, SweepCheckpointQuery query) {
        return query.apply(store.list());
    }
}
