package com.acme.finance.regreport.submission.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionPlanStores {
    private SubmissionPlanStores() {}

    public static SubmissionPlanStore newMemorySubmissionPlanStore() {
        return new MemorySubmissionPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionPlanStore newCachedSubmissionPlanStore(SubmissionPlanStore inner, int ttl, Clock clock) {
        return new CachedSubmissionPlanStore(inner, Caches.<SubmissionPlan>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<SubmissionPlan> findSubmissionPlans(SubmissionPlanStore store, SubmissionPlanQuery query) {
        return query.apply(store.list());
    }
}
