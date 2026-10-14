package com.acme.finance.revrec.schedule.defaultschedulenotice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalScheduleRuleStores {
    private SeasonalScheduleRuleStores() {}

    public static SeasonalScheduleRuleStore newMemorySeasonalScheduleRuleStore() {
        return new MemorySeasonalScheduleRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalScheduleRuleStore newCachedSeasonalScheduleRuleStore(SeasonalScheduleRuleStore inner, int ttl, Clock clock) {
        return new CachedSeasonalScheduleRuleStore(
                inner,
                Caches.<SeasonalScheduleRule>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalScheduleRule> findSeasonalScheduleRules(SeasonalScheduleRuleStore store, SeasonalScheduleRuleQuery query) {
        return query.apply(store.list());
    }
}
