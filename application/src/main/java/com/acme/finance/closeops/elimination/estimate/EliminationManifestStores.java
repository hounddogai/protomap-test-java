package com.acme.finance.closeops.elimination.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationManifestStores {
    private EliminationManifestStores() {}

    public static EliminationManifestStore newMemoryEliminationManifestStore() {
        return new MemoryEliminationManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationManifestStore newCachedEliminationManifestStore(EliminationManifestStore inner, int ttl, Clock clock) {
        return new CachedEliminationManifestStore(
                inner,
                Caches.<EliminationManifest>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<EliminationManifest> findEliminationManifests(EliminationManifestStore store, EliminationManifestQuery query) {
        return query.apply(store.list());
    }
}
