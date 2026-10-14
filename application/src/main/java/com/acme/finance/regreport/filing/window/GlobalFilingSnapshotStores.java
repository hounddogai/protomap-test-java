package com.acme.finance.regreport.filing.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalFilingSnapshotStores {
    private GlobalFilingSnapshotStores() {}

    public static GlobalFilingSnapshotStore newMemoryGlobalFilingSnapshotStore() {
        return new MemoryGlobalFilingSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalFilingSnapshotStore newCachedGlobalFilingSnapshotStore(GlobalFilingSnapshotStore inner, int ttl, Clock clock) {
        return new CachedGlobalFilingSnapshotStore(
                inner,
                Caches.<GlobalFilingSnapshot>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<GlobalFilingSnapshot> findGlobalFilingSnapshots(GlobalFilingSnapshotStore store, GlobalFilingSnapshotQuery query) {
        return query.apply(store.list());
    }
}
