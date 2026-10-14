package com.acme.finance.investor.commitment.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledCommitmentMetricStores {
    private ScheduledCommitmentMetricStores() {}

    public static ScheduledCommitmentMetricStore newMemoryScheduledCommitmentMetricStore() {
        return new MemoryScheduledCommitmentMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledCommitmentMetricStore newCachedScheduledCommitmentMetricStore(ScheduledCommitmentMetricStore inner, int ttl, Clock clock) {
        return new CachedScheduledCommitmentMetricStore(
                inner,
                Caches.<ScheduledCommitmentMetric>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledCommitmentMetric> findScheduledCommitmentMetrics(ScheduledCommitmentMetricStore store, ScheduledCommitmentMetricQuery query) {
        return query.apply(store.list());
    }
}
