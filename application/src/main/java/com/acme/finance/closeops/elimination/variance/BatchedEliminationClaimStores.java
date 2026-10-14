package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedEliminationClaimStores {
    private BatchedEliminationClaimStores() {}

    public static BatchedEliminationClaimStore newMemoryBatchedEliminationClaimStore() {
        return new MemoryBatchedEliminationClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedEliminationClaimStore newCachedBatchedEliminationClaimStore(BatchedEliminationClaimStore inner, int ttl, Clock clock) {
        return new CachedBatchedEliminationClaimStore(
                inner,
                Caches.<BatchedEliminationClaim>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<BatchedEliminationClaim> findBatchedEliminationClaims(BatchedEliminationClaimStore store, BatchedEliminationClaimQuery query) {
        return query.apply(store.list());
    }
}
