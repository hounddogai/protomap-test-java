package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanSnapshotStores {
    private HeadcountPlanSnapshotStores() {}

    public static HeadcountPlanSnapshotStore newMemoryHeadcountPlanSnapshotStore() {
        return new MemoryHeadcountPlanSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanSnapshotStore newCachedHeadcountPlanSnapshotStore(HeadcountPlanSnapshotStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanSnapshotStore(
                inner,
                Caches.<HeadcountPlanSnapshot>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<HeadcountPlanSnapshot> findHeadcountPlanSnapshots(HeadcountPlanSnapshotStore store, HeadcountPlanSnapshotQuery query) {
        return query.apply(store.list());
    }
}
