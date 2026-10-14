package com.acme.finance.credit.rating.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RatingManifestStores {
    private RatingManifestStores() {}

    public static RatingManifestStore newMemoryRatingManifestStore() {
        return new MemoryRatingManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static RatingManifestStore newCachedRatingManifestStore(RatingManifestStore inner, int ttl, Clock clock) {
        return new CachedRatingManifestStore(inner, Caches.<RatingManifest>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<RatingManifest> findRatingManifests(RatingManifestStore store, RatingManifestQuery query) {
        return query.apply(store.list());
    }
}
