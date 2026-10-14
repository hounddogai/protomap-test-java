package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduleTierStores {
    private ScheduleTierStores() {}

    public static ScheduleTierStore newMemoryScheduleTierStore() {
        return new MemoryScheduleTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduleTierStore newCachedScheduleTierStore(ScheduleTierStore inner, int ttl, Clock clock) {
        return new CachedScheduleTierStore(inner, Caches.<ScheduleTier>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ScheduleTier> findScheduleTiers(ScheduleTierStore store, ScheduleTierQuery query) {
        return query.apply(store.list());
    }
}
