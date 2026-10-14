package com.acme.finance.credit.limitbreach.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachSnapshotStores {
    private LimitBreachSnapshotStores() {}

    public static LimitBreachSnapshotStore newMemoryLimitBreachSnapshotStore() {
        return new MemoryLimitBreachSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachSnapshotStore newCachedLimitBreachSnapshotStore(LimitBreachSnapshotStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachSnapshotStore(
                inner,
                Caches.<LimitBreachSnapshot>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LimitBreachSnapshot> findLimitBreachSnapshots(LimitBreachSnapshotStore store, LimitBreachSnapshotQuery query) {
        return query.apply(store.list());
    }
}
