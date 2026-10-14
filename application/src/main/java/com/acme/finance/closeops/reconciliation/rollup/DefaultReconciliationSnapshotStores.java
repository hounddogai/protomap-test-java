package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultReconciliationSnapshotStores {
    private DefaultReconciliationSnapshotStores() {}

    public static DefaultReconciliationSnapshotStore newMemoryDefaultReconciliationSnapshotStore() {
        return new MemoryDefaultReconciliationSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultReconciliationSnapshotStore newCachedDefaultReconciliationSnapshotStore(DefaultReconciliationSnapshotStore inner, int ttl, Clock clock) {
        return new CachedDefaultReconciliationSnapshotStore(
                inner,
                Caches.<DefaultReconciliationSnapshot>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<DefaultReconciliationSnapshot> findDefaultReconciliationSnapshots(DefaultReconciliationSnapshotStore store, DefaultReconciliationSnapshotQuery query) {
        return query.apply(store.list());
    }
}
