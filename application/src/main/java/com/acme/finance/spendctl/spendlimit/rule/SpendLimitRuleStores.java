package com.acme.finance.spendctl.spendlimit.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitRuleStores {
    private SpendLimitRuleStores() {}

    public static SpendLimitRuleStore newMemorySpendLimitRuleStore() {
        return new MemorySpendLimitRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitRuleStore newCachedSpendLimitRuleStore(SpendLimitRuleStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitRuleStore(inner, Caches.<SpendLimitRule>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<SpendLimitRule> findSpendLimitRules(SpendLimitRuleStore store, SpendLimitRuleQuery query) {
        return query.apply(store.list());
    }
}
