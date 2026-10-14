package com.acme.finance.regreport.submission.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionTargetStores {
    private SubmissionTargetStores() {}

    public static SubmissionTargetStore newMemorySubmissionTargetStore() {
        return new MemorySubmissionTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionTargetStore newCachedSubmissionTargetStore(SubmissionTargetStore inner, int ttl, Clock clock) {
        return new CachedSubmissionTargetStore(inner, Caches.<SubmissionTarget>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<SubmissionTarget> findSubmissionTargets(SubmissionTargetStore store, SubmissionTargetQuery query) {
        return query.apply(store.list());
    }
}
