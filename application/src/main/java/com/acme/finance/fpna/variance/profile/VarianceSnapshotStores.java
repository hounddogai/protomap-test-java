package com.acme.finance.fpna.variance.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceSnapshotStores {
    private VarianceSnapshotStores() {}

    public static VarianceSnapshotStore newMemoryVarianceSnapshotStore() {
        return new MemoryVarianceSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceSnapshotStore newCachedVarianceSnapshotStore(VarianceSnapshotStore inner, int ttl, Clock clock) {
        return new CachedVarianceSnapshotStore(inner, Caches.<VarianceSnapshot>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<VarianceSnapshot> findVarianceSnapshots(VarianceSnapshotStore store, VarianceSnapshotQuery query) {
        return query.apply(store.list());
    }
}
