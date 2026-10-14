package com.acme.finance.regreport.submission.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionGroupStores {
    private SubmissionGroupStores() {}

    public static SubmissionGroupStore newMemorySubmissionGroupStore() {
        return new MemorySubmissionGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionGroupStore newCachedSubmissionGroupStore(SubmissionGroupStore inner, int ttl, Clock clock) {
        return new CachedSubmissionGroupStore(inner, Caches.<SubmissionGroup>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<SubmissionGroup> findSubmissionGroups(SubmissionGroupStore store, SubmissionGroupQuery query) {
        return query.apply(store.list());
    }
}
