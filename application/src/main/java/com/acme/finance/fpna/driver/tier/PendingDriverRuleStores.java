package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingDriverRuleStores {
    private PendingDriverRuleStores() {}

    public static PendingDriverRuleStore newMemoryPendingDriverRuleStore() {
        return new MemoryPendingDriverRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingDriverRuleStore newCachedPendingDriverRuleStore(PendingDriverRuleStore inner, int ttl, Clock clock) {
        return new CachedPendingDriverRuleStore(inner, Caches.<PendingDriverRule>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<PendingDriverRule> findPendingDriverRules(PendingDriverRuleStore store, PendingDriverRuleQuery query) {
        return query.apply(store.list());
    }
}
