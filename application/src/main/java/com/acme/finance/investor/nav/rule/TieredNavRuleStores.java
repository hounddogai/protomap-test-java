package com.acme.finance.investor.nav.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredNavRuleStores {
    private TieredNavRuleStores() {}

    public static TieredNavRuleStore newMemoryTieredNavRuleStore() {
        return new MemoryTieredNavRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredNavRuleStore newCachedTieredNavRuleStore(TieredNavRuleStore inner, int ttl, Clock clock) {
        return new CachedTieredNavRuleStore(inner, Caches.<TieredNavRule>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TieredNavRule> findTieredNavRules(TieredNavRuleStore store, TieredNavRuleQuery query) {
        return query.apply(store.list());
    }
}
