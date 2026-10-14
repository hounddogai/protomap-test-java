package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledAllocationDigestStores {
    private ScheduledAllocationDigestStores() {}

    public static ScheduledAllocationDigestStore newMemoryScheduledAllocationDigestStore() {
        return new MemoryScheduledAllocationDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledAllocationDigestStore newCachedScheduledAllocationDigestStore(ScheduledAllocationDigestStore inner, int ttl, Clock clock) {
        return new CachedScheduledAllocationDigestStore(
                inner,
                Caches.<ScheduledAllocationDigest>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledAllocationDigest> findScheduledAllocationDigests(ScheduledAllocationDigestStore store, ScheduledAllocationDigestQuery query) {
        return query.apply(store.list());
    }
}
