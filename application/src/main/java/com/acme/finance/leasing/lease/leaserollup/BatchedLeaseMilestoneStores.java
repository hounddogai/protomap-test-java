package com.acme.finance.leasing.lease.leaserollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedLeaseMilestoneStores {
    private BatchedLeaseMilestoneStores() {}

    public static BatchedLeaseMilestoneStore newMemoryBatchedLeaseMilestoneStore() {
        return new MemoryBatchedLeaseMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedLeaseMilestoneStore newCachedBatchedLeaseMilestoneStore(BatchedLeaseMilestoneStore inner, int ttl, Clock clock) {
        return new CachedBatchedLeaseMilestoneStore(
                inner,
                Caches.<BatchedLeaseMilestone>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<BatchedLeaseMilestone> findBatchedLeaseMilestones(BatchedLeaseMilestoneStore store, BatchedLeaseMilestoneQuery query) {
        return query.apply(store.list());
    }
}
