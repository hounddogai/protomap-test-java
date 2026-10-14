package com.acme.finance.investor.commitment.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CommitmentVarianceStores {
    private CommitmentVarianceStores() {}

    public static CommitmentVarianceStore newMemoryCommitmentVarianceStore() {
        return new MemoryCommitmentVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static CommitmentVarianceStore newCachedCommitmentVarianceStore(CommitmentVarianceStore inner, int ttl, Clock clock) {
        return new CachedCommitmentVarianceStore(inner, Caches.<CommitmentVariance>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<CommitmentVariance> findCommitmentVariances(CommitmentVarianceStore store, CommitmentVarianceQuery query) {
        return query.apply(store.list());
    }
}
