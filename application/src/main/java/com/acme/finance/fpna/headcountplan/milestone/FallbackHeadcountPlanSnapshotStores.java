package com.acme.finance.fpna.headcountplan.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackHeadcountPlanSnapshotStores {
    private FallbackHeadcountPlanSnapshotStores() {}

    public static FallbackHeadcountPlanSnapshotStore newMemoryFallbackHeadcountPlanSnapshotStore() {
        return new MemoryFallbackHeadcountPlanSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackHeadcountPlanSnapshotStore newCachedFallbackHeadcountPlanSnapshotStore(FallbackHeadcountPlanSnapshotStore inner, int ttl, Clock clock) {
        return new CachedFallbackHeadcountPlanSnapshotStore(
                inner,
                Caches.<FallbackHeadcountPlanSnapshot>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<FallbackHeadcountPlanSnapshot> findFallbackHeadcountPlanSnapshots(FallbackHeadcountPlanSnapshotStore store, FallbackHeadcountPlanSnapshotQuery query) {
        return query.apply(store.list());
    }
}
