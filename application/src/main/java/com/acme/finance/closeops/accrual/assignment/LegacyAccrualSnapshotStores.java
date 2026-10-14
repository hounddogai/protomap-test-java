package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyAccrualSnapshotStores {
    private LegacyAccrualSnapshotStores() {}

    public static LegacyAccrualSnapshotStore newMemoryLegacyAccrualSnapshotStore() {
        return new MemoryLegacyAccrualSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyAccrualSnapshotStore newCachedLegacyAccrualSnapshotStore(LegacyAccrualSnapshotStore inner, int ttl, Clock clock) {
        return new CachedLegacyAccrualSnapshotStore(
                inner,
                Caches.<LegacyAccrualSnapshot>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LegacyAccrualSnapshot> findLegacyAccrualSnapshots(LegacyAccrualSnapshotStore store, LegacyAccrualSnapshotQuery query) {
        return query.apply(store.list());
    }
}
