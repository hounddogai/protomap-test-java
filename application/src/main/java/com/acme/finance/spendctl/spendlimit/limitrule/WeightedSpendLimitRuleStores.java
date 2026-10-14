package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedSpendLimitRuleStores {
    private WeightedSpendLimitRuleStores() {}

    public static WeightedSpendLimitRuleStore newMemoryWeightedSpendLimitRuleStore() {
        return new MemoryWeightedSpendLimitRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedSpendLimitRuleStore newCachedWeightedSpendLimitRuleStore(WeightedSpendLimitRuleStore inner, int ttl, Clock clock) {
        return new CachedWeightedSpendLimitRuleStore(
                inner,
                Caches.<WeightedSpendLimitRule>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedSpendLimitRule> findWeightedSpendLimitRules(WeightedSpendLimitRuleStore store, WeightedSpendLimitRuleQuery query) {
        return query.apply(store.list());
    }
}
