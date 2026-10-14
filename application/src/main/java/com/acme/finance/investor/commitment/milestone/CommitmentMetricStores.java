package com.acme.finance.investor.commitment.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CommitmentMetricStores {
    private CommitmentMetricStores() {}

    public static CommitmentMetricStore newMemoryCommitmentMetricStore() {
        return new MemoryCommitmentMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static CommitmentMetricStore newCachedCommitmentMetricStore(CommitmentMetricStore inner, int ttl, Clock clock) {
        return new CachedCommitmentMetricStore(inner, Caches.<CommitmentMetric>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<CommitmentMetric> findCommitmentMetrics(CommitmentMetricStore store, CommitmentMetricQuery query) {
        return query.apply(store.list());
    }
}
