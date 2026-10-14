package com.acme.finance.closeops.periodclose.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseManifestStores {
    private PeriodCloseManifestStores() {}

    public static PeriodCloseManifestStore newMemoryPeriodCloseManifestStore() {
        return new MemoryPeriodCloseManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseManifestStore newCachedPeriodCloseManifestStore(PeriodCloseManifestStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseManifestStore(
                inner,
                Caches.<PeriodCloseManifest>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PeriodCloseManifest> findPeriodCloseManifests(PeriodCloseManifestStore store, PeriodCloseManifestQuery query) {
        return query.apply(store.list());
    }
}
