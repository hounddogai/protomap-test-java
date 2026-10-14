package com.acme.finance.closeops.elimination.eliminationpolicy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedEliminationPolicyStores {
    private BatchedEliminationPolicyStores() {}

    public static BatchedEliminationPolicyStore newMemoryBatchedEliminationPolicyStore() {
        return new MemoryBatchedEliminationPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedEliminationPolicyStore newCachedBatchedEliminationPolicyStore(BatchedEliminationPolicyStore inner, int ttl, Clock clock) {
        return new CachedBatchedEliminationPolicyStore(
                inner,
                Caches.<BatchedEliminationPolicy>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<BatchedEliminationPolicy> findBatchedEliminationPolicies(BatchedEliminationPolicyStore store, BatchedEliminationPolicyQuery query) {
        return query.apply(store.list());
    }
}
