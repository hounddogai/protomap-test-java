package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SchedulePreferenceStores {
    private SchedulePreferenceStores() {}

    public static SchedulePreferenceStore newMemorySchedulePreferenceStore() {
        return new MemorySchedulePreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static SchedulePreferenceStore newCachedSchedulePreferenceStore(SchedulePreferenceStore inner, int ttl, Clock clock) {
        return new CachedSchedulePreferenceStore(inner, Caches.<SchedulePreference>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<SchedulePreference> findSchedulePreferences(SchedulePreferenceStore store, SchedulePreferenceQuery query) {
        return query.apply(store.list());
    }
}
