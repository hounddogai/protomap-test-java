package com.acme.finance.cashmgmt.pool.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingPoolRuleStores {
    private PendingPoolRuleStores() {}

    public static PendingPoolRuleStore newMemoryPendingPoolRuleStore() {
        return new MemoryPendingPoolRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingPoolRuleStore newCachedPendingPoolRuleStore(PendingPoolRuleStore inner, int ttl, Clock clock) {
        return new CachedPendingPoolRuleStore(inner, Caches.<PendingPoolRule>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PendingPoolRule> findPendingPoolRules(PendingPoolRuleStore store, PendingPoolRuleQuery query) {
        return query.apply(store.list());
    }
}
