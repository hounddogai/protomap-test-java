package com.acme.finance.taxops.provision.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionSnapshotStores {
    private ProvisionSnapshotStores() {}

    public static ProvisionSnapshotStore newMemoryProvisionSnapshotStore() {
        return new MemoryProvisionSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionSnapshotStore newCachedProvisionSnapshotStore(ProvisionSnapshotStore inner, int ttl, Clock clock) {
        return new CachedProvisionSnapshotStore(inner, Caches.<ProvisionSnapshot>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ProvisionSnapshot> findProvisionSnapshots(ProvisionSnapshotStore store, ProvisionSnapshotQuery query) {
        return query.apply(store.list());
    }
}
