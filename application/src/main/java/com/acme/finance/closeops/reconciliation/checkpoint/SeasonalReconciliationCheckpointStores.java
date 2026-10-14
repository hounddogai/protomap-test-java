package com.acme.finance.closeops.reconciliation.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalReconciliationCheckpointStores {
    private SeasonalReconciliationCheckpointStores() {}

    public static SeasonalReconciliationCheckpointStore newMemorySeasonalReconciliationCheckpointStore() {
        return new MemorySeasonalReconciliationCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalReconciliationCheckpointStore newCachedSeasonalReconciliationCheckpointStore(SeasonalReconciliationCheckpointStore inner, int ttl, Clock clock) {
        return new CachedSeasonalReconciliationCheckpointStore(
                inner,
                Caches.<SeasonalReconciliationCheckpoint>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalReconciliationCheckpoint> findSeasonalReconciliationCheckpoints(SeasonalReconciliationCheckpointStore store, SeasonalReconciliationCheckpointQuery query) {
        return query.apply(store.list());
    }
}
