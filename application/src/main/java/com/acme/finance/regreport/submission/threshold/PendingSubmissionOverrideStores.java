package com.acme.finance.regreport.submission.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingSubmissionOverrideStores {
    private PendingSubmissionOverrideStores() {}

    public static PendingSubmissionOverrideStore newMemoryPendingSubmissionOverrideStore() {
        return new MemoryPendingSubmissionOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingSubmissionOverrideStore newCachedPendingSubmissionOverrideStore(PendingSubmissionOverrideStore inner, int ttl, Clock clock) {
        return new CachedPendingSubmissionOverrideStore(
                inner,
                Caches.<PendingSubmissionOverride>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PendingSubmissionOverride> findPendingSubmissionOverrides(PendingSubmissionOverrideStore store, PendingSubmissionOverrideQuery query) {
        return query.apply(store.list());
    }
}
