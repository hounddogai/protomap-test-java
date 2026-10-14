package com.acme.finance.regreport.submission.submissionmetric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionBaselineStores {
    private SubmissionBaselineStores() {}

    public static SubmissionBaselineStore newMemorySubmissionBaselineStore() {
        return new MemorySubmissionBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionBaselineStore newCachedSubmissionBaselineStore(SubmissionBaselineStore inner, int ttl, Clock clock) {
        return new CachedSubmissionBaselineStore(inner, Caches.<SubmissionBaseline>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<SubmissionBaseline> findSubmissionBaselines(SubmissionBaselineStore store, SubmissionBaselineQuery query) {
        return query.apply(store.list());
    }
}
