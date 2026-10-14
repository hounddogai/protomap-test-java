package com.acme.finance.investor.nav.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NavCheckpointStores {
    private NavCheckpointStores() {}

    public static NavCheckpointStore newMemoryNavCheckpointStore() {
        return new MemoryNavCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static NavCheckpointStore newCachedNavCheckpointStore(NavCheckpointStore inner, int ttl, Clock clock) {
        return new CachedNavCheckpointStore(inner, Caches.<NavCheckpoint>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<NavCheckpoint> findNavCheckpoints(NavCheckpointStore store, NavCheckpointQuery query) {
        return query.apply(store.list());
    }
}
