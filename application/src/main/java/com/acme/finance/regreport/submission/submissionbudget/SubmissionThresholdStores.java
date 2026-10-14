package com.acme.finance.regreport.submission.submissionbudget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionThresholdStores {
    private SubmissionThresholdStores() {}

    public static SubmissionThresholdStore newMemorySubmissionThresholdStore() {
        return new MemorySubmissionThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionThresholdStore newCachedSubmissionThresholdStore(SubmissionThresholdStore inner, int ttl, Clock clock) {
        return new CachedSubmissionThresholdStore(
                inner,
                Caches.<SubmissionThreshold>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SubmissionThreshold> findSubmissionThresholds(SubmissionThresholdStore store, SubmissionThresholdQuery query) {
        return query.apply(store.list());
    }
}
