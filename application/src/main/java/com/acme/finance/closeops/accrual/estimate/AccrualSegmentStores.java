package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualSegmentStores {
    private AccrualSegmentStores() {}

    public static AccrualSegmentStore newMemoryAccrualSegmentStore() {
        return new MemoryAccrualSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualSegmentStore newCachedAccrualSegmentStore(AccrualSegmentStore inner, int ttl, Clock clock) {
        return new CachedAccrualSegmentStore(inner, Caches.<AccrualSegment>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AccrualSegment> findAccrualSegments(AccrualSegmentStore store, AccrualSegmentQuery query) {
        return query.apply(store.list());
    }
}
