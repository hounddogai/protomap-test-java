package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseSnapshotStores {
    private RightOfUseSnapshotStores() {}

    public static RightOfUseSnapshotStore newMemoryRightOfUseSnapshotStore() {
        return new MemoryRightOfUseSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseSnapshotStore newCachedRightOfUseSnapshotStore(RightOfUseSnapshotStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseSnapshotStore(inner, Caches.<RightOfUseSnapshot>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RightOfUseSnapshot> findRightOfUseSnapshots(RightOfUseSnapshotStore store, RightOfUseSnapshotQuery query) {
        return query.apply(store.list());
    }
}
