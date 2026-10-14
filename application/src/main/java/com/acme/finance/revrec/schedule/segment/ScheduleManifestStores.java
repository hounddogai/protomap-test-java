package com.acme.finance.revrec.schedule.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduleManifestStores {
    private ScheduleManifestStores() {}

    public static ScheduleManifestStore newMemoryScheduleManifestStore() {
        return new MemoryScheduleManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduleManifestStore newCachedScheduleManifestStore(ScheduleManifestStore inner, int ttl, Clock clock) {
        return new CachedScheduleManifestStore(inner, Caches.<ScheduleManifest>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ScheduleManifest> findScheduleManifests(ScheduleManifestStore store, ScheduleManifestQuery query) {
        return query.apply(store.list());
    }
}
