package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalConsolidationSnapshotStores {
    private RegionalConsolidationSnapshotStores() {}

    public static RegionalConsolidationSnapshotStore newMemoryRegionalConsolidationSnapshotStore() {
        return new MemoryRegionalConsolidationSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalConsolidationSnapshotStore newCachedRegionalConsolidationSnapshotStore(RegionalConsolidationSnapshotStore inner, int ttl, Clock clock) {
        return new CachedRegionalConsolidationSnapshotStore(
                inner,
                Caches.<RegionalConsolidationSnapshot>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RegionalConsolidationSnapshot> findRegionalConsolidationSnapshots(RegionalConsolidationSnapshotStore store, RegionalConsolidationSnapshotQuery query) {
        return query.apply(store.list());
    }
}
