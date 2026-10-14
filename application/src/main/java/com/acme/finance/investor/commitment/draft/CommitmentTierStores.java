package com.acme.finance.investor.commitment.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CommitmentTierStores {
    private CommitmentTierStores() {}

    public static CommitmentTierStore newMemoryCommitmentTierStore() {
        return new MemoryCommitmentTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static CommitmentTierStore newCachedCommitmentTierStore(CommitmentTierStore inner, int ttl, Clock clock) {
        return new CachedCommitmentTierStore(inner, Caches.<CommitmentTier>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CommitmentTier> findCommitmentTiers(CommitmentTierStore store, CommitmentTierQuery query) {
        return query.apply(store.list());
    }
}
