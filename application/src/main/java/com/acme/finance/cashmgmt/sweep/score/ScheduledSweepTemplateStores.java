package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledSweepTemplateStores {
    private ScheduledSweepTemplateStores() {}

    public static ScheduledSweepTemplateStore newMemoryScheduledSweepTemplateStore() {
        return new MemoryScheduledSweepTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledSweepTemplateStore newCachedScheduledSweepTemplateStore(ScheduledSweepTemplateStore inner, int ttl, Clock clock) {
        return new CachedScheduledSweepTemplateStore(
                inner,
                Caches.<ScheduledSweepTemplate>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledSweepTemplate> findScheduledSweepTemplates(ScheduledSweepTemplateStore store, ScheduledSweepTemplateQuery query) {
        return query.apply(store.list());
    }
}
