package com.acme.finance.regreport.submission.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionAssignmentStores {
    private SubmissionAssignmentStores() {}

    public static SubmissionAssignmentStore newMemorySubmissionAssignmentStore() {
        return new MemorySubmissionAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionAssignmentStore newCachedSubmissionAssignmentStore(SubmissionAssignmentStore inner, int ttl, Clock clock) {
        return new CachedSubmissionAssignmentStore(
                inner,
                Caches.<SubmissionAssignment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<SubmissionAssignment> findSubmissionAssignments(SubmissionAssignmentStore store, SubmissionAssignmentQuery query) {
        return query.apply(store.list());
    }
}
