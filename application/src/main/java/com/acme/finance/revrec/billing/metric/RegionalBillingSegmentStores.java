package com.acme.finance.revrec.billing.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalBillingSegmentStores {
    private RegionalBillingSegmentStores() {}

    public static RegionalBillingSegmentStore newMemoryRegionalBillingSegmentStore() {
        return new MemoryRegionalBillingSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalBillingSegmentStore newCachedRegionalBillingSegmentStore(RegionalBillingSegmentStore inner, int ttl, Clock clock) {
        return new CachedRegionalBillingSegmentStore(
                inner,
                Caches.<RegionalBillingSegment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RegionalBillingSegment> findRegionalBillingSegments(RegionalBillingSegmentStore store, RegionalBillingSegmentQuery query) {
        return query.apply(store.list());
    }
}
