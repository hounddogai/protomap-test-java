package com.acme.finance.closeops.accrual.accrualledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultAccrualSnapshotStores {
    private DefaultAccrualSnapshotStores() {}

    public static DefaultAccrualSnapshotStore newMemoryDefaultAccrualSnapshotStore() {
        return new MemoryDefaultAccrualSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultAccrualSnapshotStore newCachedDefaultAccrualSnapshotStore(DefaultAccrualSnapshotStore inner, int ttl, Clock clock) {
        return new CachedDefaultAccrualSnapshotStore(
                inner,
                Caches.<DefaultAccrualSnapshot>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<DefaultAccrualSnapshot> findDefaultAccrualSnapshots(DefaultAccrualSnapshotStore store, DefaultAccrualSnapshotQuery query) {
        return query.apply(store.list());
    }
}
