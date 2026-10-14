package com.acme.finance.leasing.rightofuse.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryRightOfUseSnapshotStores {
    private PrimaryRightOfUseSnapshotStores() {}

    public static PrimaryRightOfUseSnapshotStore newMemoryPrimaryRightOfUseSnapshotStore() {
        return new MemoryPrimaryRightOfUseSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryRightOfUseSnapshotStore newCachedPrimaryRightOfUseSnapshotStore(PrimaryRightOfUseSnapshotStore inner, int ttl, Clock clock) {
        return new CachedPrimaryRightOfUseSnapshotStore(
                inner,
                Caches.<PrimaryRightOfUseSnapshot>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryRightOfUseSnapshot> findPrimaryRightOfUseSnapshots(PrimaryRightOfUseSnapshotStore store, PrimaryRightOfUseSnapshotQuery query) {
        return query.apply(store.list());
    }
}
