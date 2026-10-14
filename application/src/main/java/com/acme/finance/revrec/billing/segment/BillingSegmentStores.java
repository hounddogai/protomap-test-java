package com.acme.finance.revrec.billing.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingSegmentStores {
    private BillingSegmentStores() {}

    public static BillingSegmentStore newMemoryBillingSegmentStore() {
        return new MemoryBillingSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingSegmentStore newCachedBillingSegmentStore(BillingSegmentStore inner, int ttl, Clock clock) {
        return new CachedBillingSegmentStore(inner, Caches.<BillingSegment>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<BillingSegment> findBillingSegments(BillingSegmentStore store, BillingSegmentQuery query) {
        return query.apply(store.list());
    }
}
