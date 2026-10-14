package com.acme.finance.closeops.periodclose.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseSnapshotStores {
    private PeriodCloseSnapshotStores() {}

    public static PeriodCloseSnapshotStore newMemoryPeriodCloseSnapshotStore() {
        return new MemoryPeriodCloseSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseSnapshotStore newCachedPeriodCloseSnapshotStore(PeriodCloseSnapshotStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseSnapshotStore(
                inner,
                Caches.<PeriodCloseSnapshot>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PeriodCloseSnapshot> findPeriodCloseSnapshots(PeriodCloseSnapshotStore store, PeriodCloseSnapshotQuery query) {
        return query.apply(store.list());
    }
}
