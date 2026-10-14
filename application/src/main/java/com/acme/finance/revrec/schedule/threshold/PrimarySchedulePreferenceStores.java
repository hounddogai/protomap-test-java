package com.acme.finance.revrec.schedule.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimarySchedulePreferenceStores {
    private PrimarySchedulePreferenceStores() {}

    public static PrimarySchedulePreferenceStore newMemoryPrimarySchedulePreferenceStore() {
        return new MemoryPrimarySchedulePreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimarySchedulePreferenceStore newCachedPrimarySchedulePreferenceStore(PrimarySchedulePreferenceStore inner, int ttl, Clock clock) {
        return new CachedPrimarySchedulePreferenceStore(
                inner,
                Caches.<PrimarySchedulePreference>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PrimarySchedulePreference> findPrimarySchedulePreferences(PrimarySchedulePreferenceStore store, PrimarySchedulePreferenceQuery query) {
        return query.apply(store.list());
    }
}
