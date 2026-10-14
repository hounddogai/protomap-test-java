package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveEliminationCheckpointStores {
    private AdaptiveEliminationCheckpointStores() {}

    public static AdaptiveEliminationCheckpointStore newMemoryAdaptiveEliminationCheckpointStore() {
        return new MemoryAdaptiveEliminationCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveEliminationCheckpointStore newCachedAdaptiveEliminationCheckpointStore(AdaptiveEliminationCheckpointStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveEliminationCheckpointStore(
                inner,
                Caches.<AdaptiveEliminationCheckpoint>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveEliminationCheckpoint> findAdaptiveEliminationCheckpoints(AdaptiveEliminationCheckpointStore store, AdaptiveEliminationCheckpointQuery query) {
        return query.apply(store.list());
    }
}
