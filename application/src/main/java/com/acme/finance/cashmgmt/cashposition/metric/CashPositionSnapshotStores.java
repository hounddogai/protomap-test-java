package com.acme.finance.cashmgmt.cashposition.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionSnapshotStores {
    private CashPositionSnapshotStores() {}

    public static CashPositionSnapshotStore newMemoryCashPositionSnapshotStore() {
        return new MemoryCashPositionSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionSnapshotStore newCachedCashPositionSnapshotStore(CashPositionSnapshotStore inner, int ttl, Clock clock) {
        return new CachedCashPositionSnapshotStore(
                inner,
                Caches.<CashPositionSnapshot>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<CashPositionSnapshot> findCashPositionSnapshots(CashPositionSnapshotStore store, CashPositionSnapshotQuery query) {
        return query.apply(store.list());
    }
}
