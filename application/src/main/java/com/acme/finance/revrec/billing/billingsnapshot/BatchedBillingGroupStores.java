package com.acme.finance.revrec.billing.billingsnapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedBillingGroupStores {
    private BatchedBillingGroupStores() {}

    public static BatchedBillingGroupStore newMemoryBatchedBillingGroupStore() {
        return new MemoryBatchedBillingGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedBillingGroupStore newCachedBatchedBillingGroupStore(BatchedBillingGroupStore inner, int ttl, Clock clock) {
        return new CachedBatchedBillingGroupStore(inner, Caches.<BatchedBillingGroup>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<BatchedBillingGroup> findBatchedBillingGroups(BatchedBillingGroupStore store, BatchedBillingGroupQuery query) {
        return query.apply(store.list());
    }
}
