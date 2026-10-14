package com.acme.finance.investor.commitment.commitmenttarget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedCommitmentTargetStores {
    private BatchedCommitmentTargetStores() {}

    public static BatchedCommitmentTargetStore newMemoryBatchedCommitmentTargetStore() {
        return new MemoryBatchedCommitmentTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedCommitmentTargetStore newCachedBatchedCommitmentTargetStore(BatchedCommitmentTargetStore inner, int ttl, Clock clock) {
        return new CachedBatchedCommitmentTargetStore(
                inner,
                Caches.<BatchedCommitmentTarget>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<BatchedCommitmentTarget> findBatchedCommitmentTargets(BatchedCommitmentTargetStore store, BatchedCommitmentTargetQuery query) {
        return query.apply(store.list());
    }
}
