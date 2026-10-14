package com.acme.finance.regreport.submission.submissionadjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionCheckpointStores {
    private SubmissionCheckpointStores() {}

    public static SubmissionCheckpointStore newMemorySubmissionCheckpointStore() {
        return new MemorySubmissionCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionCheckpointStore newCachedSubmissionCheckpointStore(SubmissionCheckpointStore inner, int ttl, Clock clock) {
        return new CachedSubmissionCheckpointStore(
                inner,
                Caches.<SubmissionCheckpoint>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SubmissionCheckpoint> findSubmissionCheckpoints(SubmissionCheckpointStore store, SubmissionCheckpointQuery query) {
        return query.apply(store.list());
    }
}
