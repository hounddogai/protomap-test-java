package com.acme.finance.revrec.schedule.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduleRuleStores {
    private ScheduleRuleStores() {}

    public static ScheduleRuleStore newMemoryScheduleRuleStore() {
        return new MemoryScheduleRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduleRuleStore newCachedScheduleRuleStore(ScheduleRuleStore inner, int ttl, Clock clock) {
        return new CachedScheduleRuleStore(inner, Caches.<ScheduleRule>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ScheduleRule> findScheduleRules(ScheduleRuleStore store, ScheduleRuleQuery query) {
        return query.apply(store.list());
    }
}
