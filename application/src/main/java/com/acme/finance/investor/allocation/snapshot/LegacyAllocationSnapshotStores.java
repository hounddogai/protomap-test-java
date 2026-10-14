package com.acme.finance.investor.allocation.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyAllocationSnapshotStores {
    private LegacyAllocationSnapshotStores() {}

    public static LegacyAllocationSnapshotStore newMemoryLegacyAllocationSnapshotStore() {
        return new MemoryLegacyAllocationSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyAllocationSnapshotStore newCachedLegacyAllocationSnapshotStore(LegacyAllocationSnapshotStore inner, int ttl, Clock clock) {
        return new CachedLegacyAllocationSnapshotStore(
                inner,
                Caches.<LegacyAllocationSnapshot>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LegacyAllocationSnapshot> findLegacyAllocationSnapshots(LegacyAllocationSnapshotStore store, LegacyAllocationSnapshotQuery query) {
        return query.apply(store.list());
    }
}
