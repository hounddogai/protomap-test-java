package com.acme.finance.cashmgmt.cashposition.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledCashPositionCheckpointStores {
    private ScheduledCashPositionCheckpointStores() {}

    public static ScheduledCashPositionCheckpointStore newMemoryScheduledCashPositionCheckpointStore() {
        return new MemoryScheduledCashPositionCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledCashPositionCheckpointStore newCachedScheduledCashPositionCheckpointStore(ScheduledCashPositionCheckpointStore inner, int ttl, Clock clock) {
        return new CachedScheduledCashPositionCheckpointStore(
                inner,
                Caches.<ScheduledCashPositionCheckpoint>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledCashPositionCheckpoint> findScheduledCashPositionCheckpoints(ScheduledCashPositionCheckpointStore store, ScheduledCashPositionCheckpointQuery query) {
        return query.apply(store.list());
    }
}
