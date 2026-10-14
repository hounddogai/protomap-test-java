package com.acme.finance.regreport.submission.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackSubmissionOverrideStores {
    private FallbackSubmissionOverrideStores() {}

    public static FallbackSubmissionOverrideStore newMemoryFallbackSubmissionOverrideStore() {
        return new MemoryFallbackSubmissionOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackSubmissionOverrideStore newCachedFallbackSubmissionOverrideStore(FallbackSubmissionOverrideStore inner, int ttl, Clock clock) {
        return new CachedFallbackSubmissionOverrideStore(
                inner,
                Caches.<FallbackSubmissionOverride>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<FallbackSubmissionOverride> findFallbackSubmissionOverrides(FallbackSubmissionOverrideStore store, FallbackSubmissionOverrideQuery query) {
        return query.apply(store.list());
    }
}
