package com.acme.finance.credit.exposure.exposuresnapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledExposureSnapshotStores {
    private ScheduledExposureSnapshotStores() {}

    public static ScheduledExposureSnapshotStore newMemoryScheduledExposureSnapshotStore() {
        return new MemoryScheduledExposureSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledExposureSnapshotStore newCachedScheduledExposureSnapshotStore(ScheduledExposureSnapshotStore inner, int ttl, Clock clock) {
        return new CachedScheduledExposureSnapshotStore(
                inner,
                Caches.<ScheduledExposureSnapshot>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledExposureSnapshot> findScheduledExposureSnapshots(ScheduledExposureSnapshotStore store, ScheduledExposureSnapshotQuery query) {
        return query.apply(store.list());
    }
}
