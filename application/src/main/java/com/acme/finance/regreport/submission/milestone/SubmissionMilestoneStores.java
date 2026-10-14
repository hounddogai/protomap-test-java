package com.acme.finance.regreport.submission.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionMilestoneStores {
    private SubmissionMilestoneStores() {}

    public static SubmissionMilestoneStore newMemorySubmissionMilestoneStore() {
        return new MemorySubmissionMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionMilestoneStore newCachedSubmissionMilestoneStore(SubmissionMilestoneStore inner, int ttl, Clock clock) {
        return new CachedSubmissionMilestoneStore(
                inner,
                Caches.<SubmissionMilestone>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SubmissionMilestone> findSubmissionMilestones(SubmissionMilestoneStore store, SubmissionMilestoneQuery query) {
        return query.apply(store.list());
    }
}
