package com.acme.finance.regreport.submission.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionTierStores {
    private SubmissionTierStores() {}

    public static SubmissionTierStore newMemorySubmissionTierStore() {
        return new MemorySubmissionTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionTierStore newCachedSubmissionTierStore(SubmissionTierStore inner, int ttl, Clock clock) {
        return new CachedSubmissionTierStore(inner, Caches.<SubmissionTier>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<SubmissionTier> findSubmissionTiers(SubmissionTierStore store, SubmissionTierQuery query) {
        return query.apply(store.list());
    }
}
