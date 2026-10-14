package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledFilingRuleStores {
    private ScheduledFilingRuleStores() {}

    public static ScheduledFilingRuleStore newMemoryScheduledFilingRuleStore() {
        return new MemoryScheduledFilingRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledFilingRuleStore newCachedScheduledFilingRuleStore(ScheduledFilingRuleStore inner, int ttl, Clock clock) {
        return new CachedScheduledFilingRuleStore(
                inner,
                Caches.<ScheduledFilingRule>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledFilingRule> findScheduledFilingRules(ScheduledFilingRuleStore store, ScheduledFilingRuleQuery query) {
        return query.apply(store.list());
    }
}
