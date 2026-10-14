package com.acme.finance.revrec.schedule.schedulebatch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyScheduleManifestStores {
    private LegacyScheduleManifestStores() {}

    public static LegacyScheduleManifestStore newMemoryLegacyScheduleManifestStore() {
        return new MemoryLegacyScheduleManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyScheduleManifestStore newCachedLegacyScheduleManifestStore(LegacyScheduleManifestStore inner, int ttl, Clock clock) {
        return new CachedLegacyScheduleManifestStore(
                inner,
                Caches.<LegacyScheduleManifest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LegacyScheduleManifest> findLegacyScheduleManifests(LegacyScheduleManifestStore store, LegacyScheduleManifestQuery query) {
        return query.apply(store.list());
    }
}
