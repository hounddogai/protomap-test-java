package com.acme.finance.fpna.allocation.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledAllocationExceptionStores {
    private ScheduledAllocationExceptionStores() {}

    public static ScheduledAllocationExceptionStore newMemoryScheduledAllocationExceptionStore() {
        return new MemoryScheduledAllocationExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledAllocationExceptionStore newCachedScheduledAllocationExceptionStore(ScheduledAllocationExceptionStore inner, int ttl, Clock clock) {
        return new CachedScheduledAllocationExceptionStore(
                inner,
                Caches.<ScheduledAllocationException>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledAllocationException> findScheduledAllocationExceptions(ScheduledAllocationExceptionStore store, ScheduledAllocationExceptionQuery query) {
        return query.apply(store.list());
    }
}
