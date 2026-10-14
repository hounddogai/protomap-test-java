package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientTemplateScheduleStores {
    private LenientTemplateScheduleStores() {}

    public static LenientTemplateScheduleStore newMemoryLenientTemplateScheduleStore() {
        return new MemoryLenientTemplateScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientTemplateScheduleStore newCachedLenientTemplateScheduleStore(LenientTemplateScheduleStore inner, int ttl, Clock clock) {
        return new CachedLenientTemplateScheduleStore(
                inner,
                Caches.<LenientTemplateSchedule>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LenientTemplateSchedule> findLenientTemplateSchedules(LenientTemplateScheduleStore store, LenientTemplateScheduleQuery query) {
        return query.apply(store.list());
    }
}
