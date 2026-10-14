package com.acme.finance.investor.commitment.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CommitmentBaselineStores {
    private CommitmentBaselineStores() {}

    public static CommitmentBaselineStore newMemoryCommitmentBaselineStore() {
        return new MemoryCommitmentBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static CommitmentBaselineStore newCachedCommitmentBaselineStore(CommitmentBaselineStore inner, int ttl, Clock clock) {
        return new CachedCommitmentBaselineStore(inner, Caches.<CommitmentBaseline>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CommitmentBaseline> findCommitmentBaselines(CommitmentBaselineStore store, CommitmentBaselineQuery query) {
        return query.apply(store.list());
    }
}
