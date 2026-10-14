package com.acme.finance.regreport.submission.submissionadjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictSubmissionAdjustmentStores {
    private StrictSubmissionAdjustmentStores() {}

    public static StrictSubmissionAdjustmentStore newMemoryStrictSubmissionAdjustmentStore() {
        return new MemoryStrictSubmissionAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictSubmissionAdjustmentStore newCachedStrictSubmissionAdjustmentStore(StrictSubmissionAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedStrictSubmissionAdjustmentStore(
                inner,
                Caches.<StrictSubmissionAdjustment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StrictSubmissionAdjustment> findStrictSubmissionAdjustments(StrictSubmissionAdjustmentStore store, StrictSubmissionAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
