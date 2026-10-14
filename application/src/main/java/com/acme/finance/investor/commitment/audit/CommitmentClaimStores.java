package com.acme.finance.investor.commitment.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CommitmentClaimStores {
    private CommitmentClaimStores() {}

    public static CommitmentClaimStore newMemoryCommitmentClaimStore() {
        return new MemoryCommitmentClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static CommitmentClaimStore newCachedCommitmentClaimStore(CommitmentClaimStore inner, int ttl, Clock clock) {
        return new CachedCommitmentClaimStore(inner, Caches.<CommitmentClaim>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<CommitmentClaim> findCommitmentClaims(CommitmentClaimStore store, CommitmentClaimQuery query) {
        return query.apply(store.list());
    }
}
