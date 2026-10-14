package com.acme.finance.investor.nav.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackNavRuleStores {
    private FallbackNavRuleStores() {}

    public static FallbackNavRuleStore newMemoryFallbackNavRuleStore() {
        return new MemoryFallbackNavRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackNavRuleStore newCachedFallbackNavRuleStore(FallbackNavRuleStore inner, int ttl, Clock clock) {
        return new CachedFallbackNavRuleStore(inner, Caches.<FallbackNavRule>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<FallbackNavRule> findFallbackNavRules(FallbackNavRuleStore store, FallbackNavRuleQuery query) {
        return query.apply(store.list());
    }
}
