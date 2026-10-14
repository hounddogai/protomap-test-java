package com.acme.finance.closeops.periodclose.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientPeriodCloseRuleStores {
    private LenientPeriodCloseRuleStores() {}

    public static LenientPeriodCloseRuleStore newMemoryLenientPeriodCloseRuleStore() {
        return new MemoryLenientPeriodCloseRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientPeriodCloseRuleStore newCachedLenientPeriodCloseRuleStore(LenientPeriodCloseRuleStore inner, int ttl, Clock clock) {
        return new CachedLenientPeriodCloseRuleStore(
                inner,
                Caches.<LenientPeriodCloseRule>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LenientPeriodCloseRule> findLenientPeriodCloseRules(LenientPeriodCloseRuleStore store, LenientPeriodCloseRuleQuery query) {
        return query.apply(store.list());
    }
}
