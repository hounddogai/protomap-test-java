package com.acme.finance.fpna.driver.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverSnapshotStores {
    private DriverSnapshotStores() {}

    public static DriverSnapshotStore newMemoryDriverSnapshotStore() {
        return new MemoryDriverSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverSnapshotStore newCachedDriverSnapshotStore(DriverSnapshotStore inner, int ttl, Clock clock) {
        return new CachedDriverSnapshotStore(inner, Caches.<DriverSnapshot>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<DriverSnapshot> findDriverSnapshots(DriverSnapshotStore store, DriverSnapshotQuery query) {
        return query.apply(store.list());
    }
}
