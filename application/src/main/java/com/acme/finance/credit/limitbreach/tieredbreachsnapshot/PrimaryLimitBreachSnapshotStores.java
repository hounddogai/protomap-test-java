package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryLimitBreachSnapshotStores {
    private PrimaryLimitBreachSnapshotStores() {}

    public static PrimaryLimitBreachSnapshotStore newMemoryPrimaryLimitBreachSnapshotStore() {
        return new MemoryPrimaryLimitBreachSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryLimitBreachSnapshotStore newCachedPrimaryLimitBreachSnapshotStore(PrimaryLimitBreachSnapshotStore inner, int ttl, Clock clock) {
        return new CachedPrimaryLimitBreachSnapshotStore(
                inner,
                Caches.<PrimaryLimitBreachSnapshot>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryLimitBreachSnapshot> findPrimaryLimitBreachSnapshots(PrimaryLimitBreachSnapshotStore store, PrimaryLimitBreachSnapshotQuery query) {
        return query.apply(store.list());
    }
}
