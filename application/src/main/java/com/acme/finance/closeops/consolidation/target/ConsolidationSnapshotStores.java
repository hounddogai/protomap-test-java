package com.acme.finance.closeops.consolidation.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationSnapshotStores {
    private ConsolidationSnapshotStores() {}

    public static ConsolidationSnapshotStore newMemoryConsolidationSnapshotStore() {
        return new MemoryConsolidationSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationSnapshotStore newCachedConsolidationSnapshotStore(ConsolidationSnapshotStore inner, int ttl, Clock clock) {
        return new CachedConsolidationSnapshotStore(
                inner,
                Caches.<ConsolidationSnapshot>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ConsolidationSnapshot> findConsolidationSnapshots(ConsolidationSnapshotStore store, ConsolidationSnapshotQuery query) {
        return query.apply(store.list());
    }
}
