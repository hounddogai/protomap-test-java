package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationCheckpointStores {
    private ReconciliationCheckpointStores() {}

    public static ReconciliationCheckpointStore newMemoryReconciliationCheckpointStore() {
        return new MemoryReconciliationCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationCheckpointStore newCachedReconciliationCheckpointStore(ReconciliationCheckpointStore inner, int ttl, Clock clock) {
        return new CachedReconciliationCheckpointStore(
                inner,
                Caches.<ReconciliationCheckpoint>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationCheckpoint> findReconciliationCheckpoints(ReconciliationCheckpointStore store, ReconciliationCheckpointQuery query) {
        return query.apply(store.list());
    }
}
