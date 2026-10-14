package com.acme.finance.fpna.driver.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverCheckpointStores {
    private DriverCheckpointStores() {}

    public static DriverCheckpointStore newMemoryDriverCheckpointStore() {
        return new MemoryDriverCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverCheckpointStore newCachedDriverCheckpointStore(DriverCheckpointStore inner, int ttl, Clock clock) {
        return new CachedDriverCheckpointStore(inner, Caches.<DriverCheckpoint>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<DriverCheckpoint> findDriverCheckpoints(DriverCheckpointStore store, DriverCheckpointQuery query) {
        return query.apply(store.list());
    }
}
