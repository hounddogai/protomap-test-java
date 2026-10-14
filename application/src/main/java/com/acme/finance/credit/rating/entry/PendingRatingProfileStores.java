package com.acme.finance.credit.rating.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingRatingProfileStores {
    private PendingRatingProfileStores() {}

    public static PendingRatingProfileStore newMemoryPendingRatingProfileStore() {
        return new MemoryPendingRatingProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingRatingProfileStore newCachedPendingRatingProfileStore(PendingRatingProfileStore inner, int ttl, Clock clock) {
        return new CachedPendingRatingProfileStore(
                inner,
                Caches.<PendingRatingProfile>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PendingRatingProfile> findPendingRatingProfiles(PendingRatingProfileStore store, PendingRatingProfileQuery query) {
        return query.apply(store.list());
    }
}
