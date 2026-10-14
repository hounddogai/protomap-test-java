package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantCheckpointStores {
    private CovenantCheckpointStores() {}

    public static CovenantCheckpointStore newMemoryCovenantCheckpointStore() {
        return new MemoryCovenantCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantCheckpointStore newCachedCovenantCheckpointStore(CovenantCheckpointStore inner, int ttl, Clock clock) {
        return new CachedCovenantCheckpointStore(inner, Caches.<CovenantCheckpoint>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CovenantCheckpoint> findCovenantCheckpoints(CovenantCheckpointStore store, CovenantCheckpointQuery query) {
        return query.apply(store.list());
    }
}
