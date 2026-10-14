package com.acme.finance.revrec.billing.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledBillingCheckpointStores {
    private ScheduledBillingCheckpointStores() {}

    public static ScheduledBillingCheckpointStore newMemoryScheduledBillingCheckpointStore() {
        return new MemoryScheduledBillingCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledBillingCheckpointStore newCachedScheduledBillingCheckpointStore(ScheduledBillingCheckpointStore inner, int ttl, Clock clock) {
        return new CachedScheduledBillingCheckpointStore(
                inner,
                Caches.<ScheduledBillingCheckpoint>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledBillingCheckpoint> findScheduledBillingCheckpoints(ScheduledBillingCheckpointStore store, ScheduledBillingCheckpointQuery query) {
        return query.apply(store.list());
    }
}
