package com.acme.finance.revrec.schedule.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduleSnapshotStores {
    private ScheduleSnapshotStores() {}

    public static ScheduleSnapshotStore newMemoryScheduleSnapshotStore() {
        return new MemoryScheduleSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduleSnapshotStore newCachedScheduleSnapshotStore(ScheduleSnapshotStore inner, int ttl, Clock clock) {
        return new CachedScheduleSnapshotStore(inner, Caches.<ScheduleSnapshot>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ScheduleSnapshot> findScheduleSnapshots(ScheduleSnapshotStore store, ScheduleSnapshotQuery query) {
        return query.apply(store.list());
    }
}
