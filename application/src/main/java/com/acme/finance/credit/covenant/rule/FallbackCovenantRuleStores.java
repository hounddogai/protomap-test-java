package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackCovenantRuleStores {
    private FallbackCovenantRuleStores() {}

    public static FallbackCovenantRuleStore newMemoryFallbackCovenantRuleStore() {
        return new MemoryFallbackCovenantRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackCovenantRuleStore newCachedFallbackCovenantRuleStore(FallbackCovenantRuleStore inner, int ttl, Clock clock) {
        return new CachedFallbackCovenantRuleStore(
                inner,
                Caches.<FallbackCovenantRule>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<FallbackCovenantRule> findFallbackCovenantRules(FallbackCovenantRuleStore store, FallbackCovenantRuleQuery query) {
        return query.apply(store.list());
    }
}
