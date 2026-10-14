package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualLeaseRollupStores {
    private ManualLeaseRollupStores() {}

    public static ManualLeaseRollupStore newMemoryManualLeaseRollupStore() {
        return new MemoryManualLeaseRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualLeaseRollupStore newCachedManualLeaseRollupStore(ManualLeaseRollupStore inner, int ttl, Clock clock) {
        return new CachedManualLeaseRollupStore(inner, Caches.<ManualLeaseRollup>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ManualLeaseRollup> findManualLeaseRollups(ManualLeaseRollupStore store, ManualLeaseRollupQuery query) {
        return query.apply(store.list());
    }
}
