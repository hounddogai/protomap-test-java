package com.acme.finance.spendctl.spendlimit.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredSpendLimitRuleStores {
    private TieredSpendLimitRuleStores() {}

    public static TieredSpendLimitRuleStore newMemoryTieredSpendLimitRuleStore() {
        return new MemoryTieredSpendLimitRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredSpendLimitRuleStore newCachedTieredSpendLimitRuleStore(TieredSpendLimitRuleStore inner, int ttl, Clock clock) {
        return new CachedTieredSpendLimitRuleStore(
                inner,
                Caches.<TieredSpendLimitRule>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<TieredSpendLimitRule> findTieredSpendLimitRules(TieredSpendLimitRuleStore store, TieredSpendLimitRuleQuery query) {
        return query.apply(store.list());
    }
}
