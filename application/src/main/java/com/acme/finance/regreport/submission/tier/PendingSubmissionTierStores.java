package com.acme.finance.regreport.submission.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingSubmissionTierStores {
    private PendingSubmissionTierStores() {}

    public static PendingSubmissionTierStore newMemoryPendingSubmissionTierStore() {
        return new MemoryPendingSubmissionTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingSubmissionTierStore newCachedPendingSubmissionTierStore(PendingSubmissionTierStore inner, int ttl, Clock clock) {
        return new CachedPendingSubmissionTierStore(
                inner,
                Caches.<PendingSubmissionTier>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PendingSubmissionTier> findPendingSubmissionTiers(PendingSubmissionTierStore store, PendingSubmissionTierQuery query) {
        return query.apply(store.list());
    }
}
