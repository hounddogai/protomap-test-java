package com.acme.finance.revrec.performanceobligation.obligationsegment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictPerformanceObligationCheckpointStores {
    private StrictPerformanceObligationCheckpointStores() {}

    public static StrictPerformanceObligationCheckpointStore newMemoryStrictPerformanceObligationCheckpointStore() {
        return new MemoryStrictPerformanceObligationCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictPerformanceObligationCheckpointStore newCachedStrictPerformanceObligationCheckpointStore(StrictPerformanceObligationCheckpointStore inner, int ttl, Clock clock) {
        return new CachedStrictPerformanceObligationCheckpointStore(
                inner,
                Caches.<StrictPerformanceObligationCheckpoint>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<StrictPerformanceObligationCheckpoint> findStrictPerformanceObligationCheckpoints(StrictPerformanceObligationCheckpointStore store, StrictPerformanceObligationCheckpointQuery query) {
        return query.apply(store.list());
    }
}
