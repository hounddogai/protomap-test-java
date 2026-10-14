package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyCreditLineSnapshotStores {
    private LegacyCreditLineSnapshotStores() {}

    public static LegacyCreditLineSnapshotStore newMemoryLegacyCreditLineSnapshotStore() {
        return new MemoryLegacyCreditLineSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyCreditLineSnapshotStore newCachedLegacyCreditLineSnapshotStore(LegacyCreditLineSnapshotStore inner, int ttl, Clock clock) {
        return new CachedLegacyCreditLineSnapshotStore(
                inner,
                Caches.<LegacyCreditLineSnapshot>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LegacyCreditLineSnapshot> findLegacyCreditLineSnapshots(LegacyCreditLineSnapshotStore store, LegacyCreditLineSnapshotQuery query) {
        return query.apply(store.list());
    }
}
