package com.acme.finance.investor.distribution.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionSegmentStores {
    private DistributionSegmentStores() {}

    public static DistributionSegmentStore newMemoryDistributionSegmentStore() {
        return new MemoryDistributionSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionSegmentStore newCachedDistributionSegmentStore(DistributionSegmentStore inner, int ttl, Clock clock) {
        return new CachedDistributionSegmentStore(
                inner,
                Caches.<DistributionSegment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<DistributionSegment> findDistributionSegments(DistributionSegmentStore store, DistributionSegmentQuery query) {
        return query.apply(store.list());
    }
}
