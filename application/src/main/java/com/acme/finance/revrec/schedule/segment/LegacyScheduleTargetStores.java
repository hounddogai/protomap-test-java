package com.acme.finance.revrec.schedule.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyScheduleTargetStores {
    private LegacyScheduleTargetStores() {}

    public static LegacyScheduleTargetStore newMemoryLegacyScheduleTargetStore() {
        return new MemoryLegacyScheduleTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyScheduleTargetStore newCachedLegacyScheduleTargetStore(LegacyScheduleTargetStore inner, int ttl, Clock clock) {
        return new CachedLegacyScheduleTargetStore(
                inner,
                Caches.<LegacyScheduleTarget>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LegacyScheduleTarget> findLegacyScheduleTargets(LegacyScheduleTargetStore store, LegacyScheduleTargetQuery query) {
        return query.apply(store.list());
    }
}
