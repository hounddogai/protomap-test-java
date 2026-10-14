package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryRightOfUseManifestStores {
    private PrimaryRightOfUseManifestStores() {}

    public static PrimaryRightOfUseManifestStore newMemoryPrimaryRightOfUseManifestStore() {
        return new MemoryPrimaryRightOfUseManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryRightOfUseManifestStore newCachedPrimaryRightOfUseManifestStore(PrimaryRightOfUseManifestStore inner, int ttl, Clock clock) {
        return new CachedPrimaryRightOfUseManifestStore(
                inner,
                Caches.<PrimaryRightOfUseManifest>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryRightOfUseManifest> findPrimaryRightOfUseManifests(PrimaryRightOfUseManifestStore store, PrimaryRightOfUseManifestQuery query) {
        return query.apply(store.list());
    }
}
