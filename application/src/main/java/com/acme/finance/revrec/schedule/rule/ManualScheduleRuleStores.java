package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualScheduleRuleStores {
    private ManualScheduleRuleStores() {}

    public static ManualScheduleRuleStore newMemoryManualScheduleRuleStore() {
        return new MemoryManualScheduleRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualScheduleRuleStore newCachedManualScheduleRuleStore(ManualScheduleRuleStore inner, int ttl, Clock clock) {
        return new CachedManualScheduleRuleStore(inner, Caches.<ManualScheduleRule>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ManualScheduleRule> findManualScheduleRules(ManualScheduleRuleStore store, ManualScheduleRuleQuery query) {
        return query.apply(store.list());
    }
}
