package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualCheckpointStores {
    private AccrualCheckpointStores() {}

    public static AccrualCheckpointStore newMemoryAccrualCheckpointStore() {
        return new MemoryAccrualCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualCheckpointStore newCachedAccrualCheckpointStore(AccrualCheckpointStore inner, int ttl, Clock clock) {
        return new CachedAccrualCheckpointStore(inner, Caches.<AccrualCheckpoint>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<AccrualCheckpoint> findAccrualCheckpoints(AccrualCheckpointStore store, AccrualCheckpointQuery query) {
        return query.apply(store.list());
    }
}
