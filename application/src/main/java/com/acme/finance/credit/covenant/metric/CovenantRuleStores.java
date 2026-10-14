package com.acme.finance.credit.covenant.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantRuleStores {
    private CovenantRuleStores() {}

    public static CovenantRuleStore newMemoryCovenantRuleStore() {
        return new MemoryCovenantRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantRuleStore newCachedCovenantRuleStore(CovenantRuleStore inner, int ttl, Clock clock) {
        return new CachedCovenantRuleStore(inner, Caches.<CovenantRule>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CovenantRule> findCovenantRules(CovenantRuleStore store, CovenantRuleQuery query) {
        return query.apply(store.list());
    }
}
