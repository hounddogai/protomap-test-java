package com.acme.finance.credit.limitbreach.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalLimitBreachSnapshotStores {
    private RegionalLimitBreachSnapshotStores() {}

    public static RegionalLimitBreachSnapshotStore newMemoryRegionalLimitBreachSnapshotStore() {
        return new MemoryRegionalLimitBreachSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalLimitBreachSnapshotStore newCachedRegionalLimitBreachSnapshotStore(RegionalLimitBreachSnapshotStore inner, int ttl, Clock clock) {
        return new CachedRegionalLimitBreachSnapshotStore(
                inner,
                Caches.<RegionalLimitBreachSnapshot>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RegionalLimitBreachSnapshot> findRegionalLimitBreachSnapshots(RegionalLimitBreachSnapshotStore store, RegionalLimitBreachSnapshotQuery query) {
        return query.apply(store.list());
    }
}
