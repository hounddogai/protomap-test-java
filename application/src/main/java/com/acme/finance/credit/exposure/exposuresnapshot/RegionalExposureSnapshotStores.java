package com.acme.finance.credit.exposure.exposuresnapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalExposureSnapshotStores {
    private RegionalExposureSnapshotStores() {}

    public static RegionalExposureSnapshotStore newMemoryRegionalExposureSnapshotStore() {
        return new MemoryRegionalExposureSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalExposureSnapshotStore newCachedRegionalExposureSnapshotStore(RegionalExposureSnapshotStore inner, int ttl, Clock clock) {
        return new CachedRegionalExposureSnapshotStore(
                inner,
                Caches.<RegionalExposureSnapshot>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RegionalExposureSnapshot> findRegionalExposureSnapshots(RegionalExposureSnapshotStore store, RegionalExposureSnapshotQuery query) {
        return query.apply(store.list());
    }
}
