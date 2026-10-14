package com.acme.finance.regreport.submission.submissionmetric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingSubmissionMetricStores {
    private PendingSubmissionMetricStores() {}

    public static PendingSubmissionMetricStore newMemoryPendingSubmissionMetricStore() {
        return new MemoryPendingSubmissionMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingSubmissionMetricStore newCachedPendingSubmissionMetricStore(PendingSubmissionMetricStore inner, int ttl, Clock clock) {
        return new CachedPendingSubmissionMetricStore(
                inner,
                Caches.<PendingSubmissionMetric>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PendingSubmissionMetric> findPendingSubmissionMetrics(PendingSubmissionMetricStore store, PendingSubmissionMetricQuery query) {
        return query.apply(store.list());
    }
}
