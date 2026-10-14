package com.acme.finance.regreport.submission.submissionrequest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveSubmissionThresholdStores {
    private AdaptiveSubmissionThresholdStores() {}

    public static AdaptiveSubmissionThresholdStore newMemoryAdaptiveSubmissionThresholdStore() {
        return new MemoryAdaptiveSubmissionThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveSubmissionThresholdStore newCachedAdaptiveSubmissionThresholdStore(AdaptiveSubmissionThresholdStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveSubmissionThresholdStore(
                inner,
                Caches.<AdaptiveSubmissionThreshold>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveSubmissionThreshold> findAdaptiveSubmissionThresholds(AdaptiveSubmissionThresholdStore store, AdaptiveSubmissionThresholdQuery query) {
        return query.apply(store.list());
    }
}
