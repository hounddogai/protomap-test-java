package com.acme.finance.closeops.elimination.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedEliminationCheckpointStores {
    private CappedEliminationCheckpointStores() {}

    public static CappedEliminationCheckpointStore newMemoryCappedEliminationCheckpointStore() {
        return new MemoryCappedEliminationCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedEliminationCheckpointStore newCachedCappedEliminationCheckpointStore(CappedEliminationCheckpointStore inner, int ttl, Clock clock) {
        return new CachedCappedEliminationCheckpointStore(
                inner,
                Caches.<CappedEliminationCheckpoint>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<CappedEliminationCheckpoint> findCappedEliminationCheckpoints(CappedEliminationCheckpointStore store, CappedEliminationCheckpointQuery query) {
        return query.apply(store.list());
    }
}
