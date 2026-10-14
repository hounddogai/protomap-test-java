package com.acme.finance.fpna.headcountplan.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanManifestStores {
    private HeadcountPlanManifestStores() {}

    public static HeadcountPlanManifestStore newMemoryHeadcountPlanManifestStore() {
        return new MemoryHeadcountPlanManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanManifestStore newCachedHeadcountPlanManifestStore(HeadcountPlanManifestStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanManifestStore(
                inner,
                Caches.<HeadcountPlanManifest>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<HeadcountPlanManifest> findHeadcountPlanManifests(HeadcountPlanManifestStore store, HeadcountPlanManifestQuery query) {
        return query.apply(store.list());
    }
}
