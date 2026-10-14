package com.acme.finance.credit.exposure.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ExposureSnapshotStores {
    private ExposureSnapshotStores() {}

    public static ExposureSnapshotStore newMemoryExposureSnapshotStore() {
        return new MemoryExposureSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static ExposureSnapshotStore newCachedExposureSnapshotStore(ExposureSnapshotStore inner, int ttl, Clock clock) {
        return new CachedExposureSnapshotStore(inner, Caches.<ExposureSnapshot>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ExposureSnapshot> findExposureSnapshots(ExposureSnapshotStore store, ExposureSnapshotQuery query) {
        return query.apply(store.list());
    }
}
