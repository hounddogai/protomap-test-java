package com.acme.finance.regreport.submission.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionRollupStores {
    private SubmissionRollupStores() {}

    public static SubmissionRollupStore newMemorySubmissionRollupStore() {
        return new MemorySubmissionRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionRollupStore newCachedSubmissionRollupStore(SubmissionRollupStore inner, int ttl, Clock clock) {
        return new CachedSubmissionRollupStore(inner, Caches.<SubmissionRollup>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<SubmissionRollup> findSubmissionRollups(SubmissionRollupStore store, SubmissionRollupQuery query) {
        return query.apply(store.list());
    }
}
