package com.acme.finance.regreport.submission.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionAdjustmentStores {
    private SubmissionAdjustmentStores() {}

    public static SubmissionAdjustmentStore newMemorySubmissionAdjustmentStore() {
        return new MemorySubmissionAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionAdjustmentStore newCachedSubmissionAdjustmentStore(SubmissionAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedSubmissionAdjustmentStore(
                inner,
                Caches.<SubmissionAdjustment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SubmissionAdjustment> findSubmissionAdjustments(SubmissionAdjustmentStore store, SubmissionAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
