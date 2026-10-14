package com.acme.finance.investor.distribution.distributionsnapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientDistributionManifestStores {
    private LenientDistributionManifestStores() {}

    public static LenientDistributionManifestStore newMemoryLenientDistributionManifestStore() {
        return new MemoryLenientDistributionManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientDistributionManifestStore newCachedLenientDistributionManifestStore(LenientDistributionManifestStore inner, int ttl, Clock clock) {
        return new CachedLenientDistributionManifestStore(
                inner,
                Caches.<LenientDistributionManifest>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LenientDistributionManifest> findLenientDistributionManifests(LenientDistributionManifestStore store, LenientDistributionManifestQuery query) {
        return query.apply(store.list());
    }
}
