package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedScenarioWindowStores {
    private BatchedScenarioWindowStores() {}

    public static BatchedScenarioWindowStore newMemoryBatchedScenarioWindowStore() {
        return new MemoryBatchedScenarioWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedScenarioWindowStore newCachedBatchedScenarioWindowStore(BatchedScenarioWindowStore inner, int ttl, Clock clock) {
        return new CachedBatchedScenarioWindowStore(
                inner,
                Caches.<BatchedScenarioWindow>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<BatchedScenarioWindow> findBatchedScenarioWindows(BatchedScenarioWindowStore store, BatchedScenarioWindowQuery query) {
        return query.apply(store.list());
    }
}
