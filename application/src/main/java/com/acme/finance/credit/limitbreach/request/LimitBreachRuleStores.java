package com.acme.finance.credit.limitbreach.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachRuleStores {
    private LimitBreachRuleStores() {}

    public static LimitBreachRuleStore newMemoryLimitBreachRuleStore() {
        return new MemoryLimitBreachRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachRuleStore newCachedLimitBreachRuleStore(LimitBreachRuleStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachRuleStore(inner, Caches.<LimitBreachRule>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<LimitBreachRule> findLimitBreachRules(LimitBreachRuleStore store, LimitBreachRuleQuery query) {
        return query.apply(store.list());
    }
}
