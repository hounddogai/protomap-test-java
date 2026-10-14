package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationSegmentStores {
    private ReconciliationSegmentStores() {}

    public static ReconciliationSegmentStore newMemoryReconciliationSegmentStore() {
        return new MemoryReconciliationSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationSegmentStore newCachedReconciliationSegmentStore(ReconciliationSegmentStore inner, int ttl, Clock clock) {
        return new CachedReconciliationSegmentStore(
                inner,
                Caches.<ReconciliationSegment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationSegment> findReconciliationSegments(ReconciliationSegmentStore store, ReconciliationSegmentQuery query) {
        return query.apply(store.list());
    }
}
