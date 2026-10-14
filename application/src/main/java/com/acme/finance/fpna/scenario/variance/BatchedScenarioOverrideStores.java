package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedScenarioOverrideStores {
    private BatchedScenarioOverrideStores() {}

    public static BatchedScenarioOverrideStore newMemoryBatchedScenarioOverrideStore() {
        return new MemoryBatchedScenarioOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedScenarioOverrideStore newCachedBatchedScenarioOverrideStore(BatchedScenarioOverrideStore inner, int ttl, Clock clock) {
        return new CachedBatchedScenarioOverrideStore(
                inner,
                Caches.<BatchedScenarioOverride>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<BatchedScenarioOverride> findBatchedScenarioOverrides(BatchedScenarioOverrideStore store, BatchedScenarioOverrideQuery query) {
        return query.apply(store.list());
    }
}
