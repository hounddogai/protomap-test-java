package com.acme.finance.closeops.reconciliation.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingReconciliationSegmentStores {
    private RollingReconciliationSegmentStores() {}

    public static RollingReconciliationSegmentStore newMemoryRollingReconciliationSegmentStore() {
        return new MemoryRollingReconciliationSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingReconciliationSegmentStore newCachedRollingReconciliationSegmentStore(RollingReconciliationSegmentStore inner, int ttl, Clock clock) {
        return new CachedRollingReconciliationSegmentStore(
                inner,
                Caches.<RollingReconciliationSegment>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RollingReconciliationSegment> findRollingReconciliationSegments(RollingReconciliationSegmentStore store, RollingReconciliationSegmentQuery query) {
        return query.apply(store.list());
    }
}
