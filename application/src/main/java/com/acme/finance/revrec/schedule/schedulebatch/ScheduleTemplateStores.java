package com.acme.finance.revrec.schedule.schedulebatch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduleTemplateStores {
    private ScheduleTemplateStores() {}

    public static ScheduleTemplateStore newMemoryScheduleTemplateStore() {
        return new MemoryScheduleTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduleTemplateStore newCachedScheduleTemplateStore(ScheduleTemplateStore inner, int ttl, Clock clock) {
        return new CachedScheduleTemplateStore(inner, Caches.<ScheduleTemplate>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ScheduleTemplate> findScheduleTemplates(ScheduleTemplateStore store, ScheduleTemplateQuery query) {
        return query.apply(store.list());
    }
}
