package com.acme.finance.regreport.submission.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionRequestStores {
    private SubmissionRequestStores() {}

    public static SubmissionRequestStore newMemorySubmissionRequestStore() {
        return new MemorySubmissionRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionRequestStore newCachedSubmissionRequestStore(SubmissionRequestStore inner, int ttl, Clock clock) {
        return new CachedSubmissionRequestStore(inner, Caches.<SubmissionRequest>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SubmissionRequest> findSubmissionRequests(SubmissionRequestStore store, SubmissionRequestQuery query) {
        return query.apply(store.list());
    }
}
