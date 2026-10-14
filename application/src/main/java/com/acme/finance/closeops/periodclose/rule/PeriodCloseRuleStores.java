package com.acme.finance.closeops.periodclose.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseRuleStores {
    private PeriodCloseRuleStores() {}

    public static PeriodCloseRuleStore newMemoryPeriodCloseRuleStore() {
        return new MemoryPeriodCloseRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseRuleStore newCachedPeriodCloseRuleStore(PeriodCloseRuleStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseRuleStore(inner, Caches.<PeriodCloseRule>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PeriodCloseRule> findPeriodCloseRules(PeriodCloseRuleStore store, PeriodCloseRuleQuery query) {
        return query.apply(store.list());
    }
}
