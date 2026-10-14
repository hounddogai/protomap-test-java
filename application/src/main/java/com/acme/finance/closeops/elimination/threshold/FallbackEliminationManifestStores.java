package com.acme.finance.closeops.elimination.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackEliminationManifestStores {
    private FallbackEliminationManifestStores() {}

    public static FallbackEliminationManifestStore newMemoryFallbackEliminationManifestStore() {
        return new MemoryFallbackEliminationManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackEliminationManifestStore newCachedFallbackEliminationManifestStore(FallbackEliminationManifestStore inner, int ttl, Clock clock) {
        return new CachedFallbackEliminationManifestStore(
                inner,
                Caches.<FallbackEliminationManifest>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<FallbackEliminationManifest> findFallbackEliminationManifests(FallbackEliminationManifestStore store, FallbackEliminationManifestQuery query) {
        return query.apply(store.list());
    }
}
