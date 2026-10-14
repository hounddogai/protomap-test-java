package com.acme.finance.spendctl.purchasecard.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledPurchaseCardCheckpointStores {
    private ScheduledPurchaseCardCheckpointStores() {}

    public static ScheduledPurchaseCardCheckpointStore newMemoryScheduledPurchaseCardCheckpointStore() {
        return new MemoryScheduledPurchaseCardCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledPurchaseCardCheckpointStore newCachedScheduledPurchaseCardCheckpointStore(ScheduledPurchaseCardCheckpointStore inner, int ttl, Clock clock) {
        return new CachedScheduledPurchaseCardCheckpointStore(
                inner,
                Caches.<ScheduledPurchaseCardCheckpoint>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledPurchaseCardCheckpoint> findScheduledPurchaseCardCheckpoints(ScheduledPurchaseCardCheckpointStore store, ScheduledPurchaseCardCheckpointQuery query) {
        return query.apply(store.list());
    }
}
