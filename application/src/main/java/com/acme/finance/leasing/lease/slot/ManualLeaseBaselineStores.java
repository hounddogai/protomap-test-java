package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualLeaseBaselineStores {
    private ManualLeaseBaselineStores() {}

    public static ManualLeaseBaselineStore newMemoryManualLeaseBaselineStore() {
        return new MemoryManualLeaseBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualLeaseBaselineStore newCachedManualLeaseBaselineStore(ManualLeaseBaselineStore inner, int ttl, Clock clock) {
        return new CachedManualLeaseBaselineStore(
                inner,
                Caches.<ManualLeaseBaseline>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ManualLeaseBaseline> findManualLeaseBaselines(ManualLeaseBaselineStore store, ManualLeaseBaselineQuery query) {
        return query.apply(store.list());
    }
}
