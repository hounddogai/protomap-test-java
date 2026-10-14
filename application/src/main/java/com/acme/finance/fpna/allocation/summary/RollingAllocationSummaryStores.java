package com.acme.finance.fpna.allocation.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingAllocationSummaryStores {
    private RollingAllocationSummaryStores() {}

    public static RollingAllocationSummaryStore newMemoryRollingAllocationSummaryStore() {
        return new MemoryRollingAllocationSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingAllocationSummaryStore newCachedRollingAllocationSummaryStore(RollingAllocationSummaryStore inner, int ttl, Clock clock) {
        return new CachedRollingAllocationSummaryStore(
                inner,
                Caches.<RollingAllocationSummary>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RollingAllocationSummary> findRollingAllocationSummaries(RollingAllocationSummaryStore store, RollingAllocationSummaryQuery query) {
        return query.apply(store.list());
    }
}
