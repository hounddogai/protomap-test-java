package com.acme.finance.investor.commitment.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CommitmentScoreStores {
    private CommitmentScoreStores() {}

    public static CommitmentScoreStore newMemoryCommitmentScoreStore() {
        return new MemoryCommitmentScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static CommitmentScoreStore newCachedCommitmentScoreStore(CommitmentScoreStore inner, int ttl, Clock clock) {
        return new CachedCommitmentScoreStore(inner, Caches.<CommitmentScore>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CommitmentScore> findCommitmentScores(CommitmentScoreStore store, CommitmentScoreQuery query) {
        return query.apply(store.list());
    }
}
