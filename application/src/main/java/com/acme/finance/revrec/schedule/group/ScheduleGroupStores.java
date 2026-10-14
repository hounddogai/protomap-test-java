package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduleGroupStores {
    private ScheduleGroupStores() {}

    public static ScheduleGroupStore newMemoryScheduleGroupStore() {
        return new MemoryScheduleGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduleGroupStore newCachedScheduleGroupStore(ScheduleGroupStore inner, int ttl, Clock clock) {
        return new CachedScheduleGroupStore(inner, Caches.<ScheduleGroup>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ScheduleGroup> findScheduleGroups(ScheduleGroupStore store, ScheduleGroupQuery query) {
        return query.apply(store.list());
    }
}
