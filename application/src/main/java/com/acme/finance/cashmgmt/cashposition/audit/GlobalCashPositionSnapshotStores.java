package com.acme.finance.cashmgmt.cashposition.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalCashPositionSnapshotStores {
    private GlobalCashPositionSnapshotStores() {}

    public static GlobalCashPositionSnapshotStore newMemoryGlobalCashPositionSnapshotStore() {
        return new MemoryGlobalCashPositionSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalCashPositionSnapshotStore newCachedGlobalCashPositionSnapshotStore(GlobalCashPositionSnapshotStore inner, int ttl, Clock clock) {
        return new CachedGlobalCashPositionSnapshotStore(
                inner,
                Caches.<GlobalCashPositionSnapshot>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<GlobalCashPositionSnapshot> findGlobalCashPositionSnapshots(GlobalCashPositionSnapshotStore store, GlobalCashPositionSnapshotQuery query) {
        return query.apply(store.list());
    }
}
