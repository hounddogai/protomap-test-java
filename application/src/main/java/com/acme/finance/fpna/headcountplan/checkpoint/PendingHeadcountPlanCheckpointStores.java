package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingHeadcountPlanCheckpointStores {
    private PendingHeadcountPlanCheckpointStores() {}

    public static PendingHeadcountPlanCheckpointStore newMemoryPendingHeadcountPlanCheckpointStore() {
        return new MemoryPendingHeadcountPlanCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingHeadcountPlanCheckpointStore newCachedPendingHeadcountPlanCheckpointStore(PendingHeadcountPlanCheckpointStore inner, int ttl, Clock clock) {
        return new CachedPendingHeadcountPlanCheckpointStore(
                inner,
                Caches.<PendingHeadcountPlanCheckpoint>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingHeadcountPlanCheckpoint> findPendingHeadcountPlanCheckpoints(PendingHeadcountPlanCheckpointStore store, PendingHeadcountPlanCheckpointQuery query) {
        return query.apply(store.list());
    }
}
