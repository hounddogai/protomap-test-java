package com.acme.finance.fpna.headcountplan.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalHeadcountPlanManifestStores {
    private RegionalHeadcountPlanManifestStores() {}

    public static RegionalHeadcountPlanManifestStore newMemoryRegionalHeadcountPlanManifestStore() {
        return new MemoryRegionalHeadcountPlanManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalHeadcountPlanManifestStore newCachedRegionalHeadcountPlanManifestStore(RegionalHeadcountPlanManifestStore inner, int ttl, Clock clock) {
        return new CachedRegionalHeadcountPlanManifestStore(
                inner,
                Caches.<RegionalHeadcountPlanManifest>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RegionalHeadcountPlanManifest> findRegionalHeadcountPlanManifests(RegionalHeadcountPlanManifestStore store, RegionalHeadcountPlanManifestQuery query) {
        return query.apply(store.list());
    }
}
