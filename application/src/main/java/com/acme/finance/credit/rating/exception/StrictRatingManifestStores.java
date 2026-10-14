package com.acme.finance.credit.rating.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictRatingManifestStores {
    private StrictRatingManifestStores() {}

    public static StrictRatingManifestStore newMemoryStrictRatingManifestStore() {
        return new MemoryStrictRatingManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictRatingManifestStore newCachedStrictRatingManifestStore(StrictRatingManifestStore inner, int ttl, Clock clock) {
        return new CachedStrictRatingManifestStore(
                inner,
                Caches.<StrictRatingManifest>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<StrictRatingManifest> findStrictRatingManifests(StrictRatingManifestStore store, StrictRatingManifestQuery query) {
        return query.apply(store.list());
    }
}
