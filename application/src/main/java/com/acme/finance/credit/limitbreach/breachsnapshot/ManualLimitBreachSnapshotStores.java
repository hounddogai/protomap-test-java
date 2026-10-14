package com.acme.finance.credit.limitbreach.breachsnapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualLimitBreachSnapshotStores {
    private ManualLimitBreachSnapshotStores() {}

    public static ManualLimitBreachSnapshotStore newMemoryManualLimitBreachSnapshotStore() {
        return new MemoryManualLimitBreachSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualLimitBreachSnapshotStore newCachedManualLimitBreachSnapshotStore(ManualLimitBreachSnapshotStore inner, int ttl, Clock clock) {
        return new CachedManualLimitBreachSnapshotStore(
                inner,
                Caches.<ManualLimitBreachSnapshot>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ManualLimitBreachSnapshot> findManualLimitBreachSnapshots(ManualLimitBreachSnapshotStore store, ManualLimitBreachSnapshotQuery query) {
        return query.apply(store.list());
    }
}
