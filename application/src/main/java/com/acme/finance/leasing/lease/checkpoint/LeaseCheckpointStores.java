package com.acme.finance.leasing.lease.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseCheckpointStores {
    private LeaseCheckpointStores() {}

    public static LeaseCheckpointStore newMemoryLeaseCheckpointStore() {
        return new MemoryLeaseCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseCheckpointStore newCachedLeaseCheckpointStore(LeaseCheckpointStore inner, int ttl, Clock clock) {
        return new CachedLeaseCheckpointStore(inner, Caches.<LeaseCheckpoint>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<LeaseCheckpoint> findLeaseCheckpoints(LeaseCheckpointStore store, LeaseCheckpointQuery query) {
        return query.apply(store.list());
    }
}
