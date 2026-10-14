package com.acme.finance.revrec.schedule.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyScheduleSnapshotStores {
    private LegacyScheduleSnapshotStores() {}

    public static LegacyScheduleSnapshotStore newMemoryLegacyScheduleSnapshotStore() {
        return new MemoryLegacyScheduleSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyScheduleSnapshotStore newCachedLegacyScheduleSnapshotStore(LegacyScheduleSnapshotStore inner, int ttl, Clock clock) {
        return new CachedLegacyScheduleSnapshotStore(
                inner,
                Caches.<LegacyScheduleSnapshot>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LegacyScheduleSnapshot> findLegacyScheduleSnapshots(LegacyScheduleSnapshotStore store, LegacyScheduleSnapshotQuery query) {
        return query.apply(store.list());
    }
}
