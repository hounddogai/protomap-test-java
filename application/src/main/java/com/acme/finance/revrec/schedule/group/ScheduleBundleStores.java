package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduleBundleStores {
    private ScheduleBundleStores() {}

    public static ScheduleBundleStore newMemoryScheduleBundleStore() {
        return new MemoryScheduleBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduleBundleStore newCachedScheduleBundleStore(ScheduleBundleStore inner, int ttl, Clock clock) {
        return new CachedScheduleBundleStore(inner, Caches.<ScheduleBundle>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ScheduleBundle> findScheduleBundles(ScheduleBundleStore store, ScheduleBundleQuery query) {
        return query.apply(store.list());
    }
}
