package com.acme.finance.regreport.submission.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionOverrideStores {
    private SubmissionOverrideStores() {}

    public static SubmissionOverrideStore newMemorySubmissionOverrideStore() {
        return new MemorySubmissionOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionOverrideStore newCachedSubmissionOverrideStore(SubmissionOverrideStore inner, int ttl, Clock clock) {
        return new CachedSubmissionOverrideStore(inner, Caches.<SubmissionOverride>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<SubmissionOverride> findSubmissionOverrides(SubmissionOverrideStore store, SubmissionOverrideQuery query) {
        return query.apply(store.list());
    }
}
