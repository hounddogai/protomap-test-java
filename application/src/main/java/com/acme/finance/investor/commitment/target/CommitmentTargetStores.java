package com.acme.finance.investor.commitment.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CommitmentTargetStores {
    private CommitmentTargetStores() {}

    public static CommitmentTargetStore newMemoryCommitmentTargetStore() {
        return new MemoryCommitmentTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static CommitmentTargetStore newCachedCommitmentTargetStore(CommitmentTargetStore inner, int ttl, Clock clock) {
        return new CachedCommitmentTargetStore(inner, Caches.<CommitmentTarget>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CommitmentTarget> findCommitmentTargets(CommitmentTargetStore store, CommitmentTargetQuery query) {
        return query.apply(store.list());
    }
}
