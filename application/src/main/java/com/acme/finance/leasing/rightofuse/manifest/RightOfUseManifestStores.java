package com.acme.finance.leasing.rightofuse.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseManifestStores {
    private RightOfUseManifestStores() {}

    public static RightOfUseManifestStore newMemoryRightOfUseManifestStore() {
        return new MemoryRightOfUseManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseManifestStore newCachedRightOfUseManifestStore(RightOfUseManifestStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseManifestStore(inner, Caches.<RightOfUseManifest>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RightOfUseManifest> findRightOfUseManifests(RightOfUseManifestStore store, RightOfUseManifestQuery query) {
        return query.apply(store.list());
    }
}
