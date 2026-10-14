package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualRuleStores {
    private AccrualRuleStores() {}

    public static AccrualRuleStore newMemoryAccrualRuleStore() {
        return new MemoryAccrualRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualRuleStore newCachedAccrualRuleStore(AccrualRuleStore inner, int ttl, Clock clock) {
        return new CachedAccrualRuleStore(inner, Caches.<AccrualRule>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<AccrualRule> findAccrualRules(AccrualRuleStore store, AccrualRuleQuery query) {
        return query.apply(store.list());
    }
}
