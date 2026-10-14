package com.acme.finance.leasing.renewal.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingRenewalCheckpointStores {
    private PendingRenewalCheckpointStores() {}

    public static PendingRenewalCheckpointStore newMemoryPendingRenewalCheckpointStore() {
        return new MemoryPendingRenewalCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingRenewalCheckpointStore newCachedPendingRenewalCheckpointStore(PendingRenewalCheckpointStore inner, int ttl, Clock clock) {
        return new CachedPendingRenewalCheckpointStore(
                inner,
                Caches.<PendingRenewalCheckpoint>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingRenewalCheckpoint> findPendingRenewalCheckpoints(PendingRenewalCheckpointStore store, PendingRenewalCheckpointQuery query) {
        return query.apply(store.list());
    }
}
