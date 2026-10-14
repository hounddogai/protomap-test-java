package com.acme.finance.leasing.renewal.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalSegmentStores {
    private RenewalSegmentStores() {}

    public static RenewalSegmentStore newMemoryRenewalSegmentStore() {
        return new MemoryRenewalSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalSegmentStore newCachedRenewalSegmentStore(RenewalSegmentStore inner, int ttl, Clock clock) {
        return new CachedRenewalSegmentStore(inner, Caches.<RenewalSegment>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<RenewalSegment> findRenewalSegments(RenewalSegmentStore store, RenewalSegmentQuery query) {
        return query.apply(store.list());
    }
}
