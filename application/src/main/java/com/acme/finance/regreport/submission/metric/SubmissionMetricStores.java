package com.acme.finance.regreport.submission.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionMetricStores {
    private SubmissionMetricStores() {}

    public static SubmissionMetricStore newMemorySubmissionMetricStore() {
        return new MemorySubmissionMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionMetricStore newCachedSubmissionMetricStore(SubmissionMetricStore inner, int ttl, Clock clock) {
        return new CachedSubmissionMetricStore(inner, Caches.<SubmissionMetric>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SubmissionMetric> findSubmissionMetrics(SubmissionMetricStore store, SubmissionMetricQuery query) {
        return query.apply(store.list());
    }
}
