package com.acme.finance.regreport.submission.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionSegmentStores {
    private SubmissionSegmentStores() {}

    public static SubmissionSegmentStore newMemorySubmissionSegmentStore() {
        return new MemorySubmissionSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionSegmentStore newCachedSubmissionSegmentStore(SubmissionSegmentStore inner, int ttl, Clock clock) {
        return new CachedSubmissionSegmentStore(inner, Caches.<SubmissionSegment>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<SubmissionSegment> findSubmissionSegments(SubmissionSegmentStore store, SubmissionSegmentQuery query) {
        return query.apply(store.list());
    }
}
