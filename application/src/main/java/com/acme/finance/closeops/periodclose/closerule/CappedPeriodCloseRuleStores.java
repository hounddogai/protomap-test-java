package com.acme.finance.closeops.periodclose.closerule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedPeriodCloseRuleStores {
    private CappedPeriodCloseRuleStores() {}

    public static CappedPeriodCloseRuleStore newMemoryCappedPeriodCloseRuleStore() {
        return new MemoryCappedPeriodCloseRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedPeriodCloseRuleStore newCachedCappedPeriodCloseRuleStore(CappedPeriodCloseRuleStore inner, int ttl, Clock clock) {
        return new CachedCappedPeriodCloseRuleStore(
                inner,
                Caches.<CappedPeriodCloseRule>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<CappedPeriodCloseRule> findCappedPeriodCloseRules(CappedPeriodCloseRuleStore store, CappedPeriodCloseRuleQuery query) {
        return query.apply(store.list());
    }
}
