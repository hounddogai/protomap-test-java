package com.acme.finance.investor.commitment.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CommitmentAdjustmentStores {
    private CommitmentAdjustmentStores() {}

    public static CommitmentAdjustmentStore newMemoryCommitmentAdjustmentStore() {
        return new MemoryCommitmentAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static CommitmentAdjustmentStore newCachedCommitmentAdjustmentStore(CommitmentAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedCommitmentAdjustmentStore(
                inner,
                Caches.<CommitmentAdjustment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<CommitmentAdjustment> findCommitmentAdjustments(CommitmentAdjustmentStore store, CommitmentAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
