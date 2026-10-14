package com.acme.finance.investor.distribution.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionRuleStores {
    private DistributionRuleStores() {}

    public static DistributionRuleStore newMemoryDistributionRuleStore() {
        return new MemoryDistributionRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionRuleStore newCachedDistributionRuleStore(DistributionRuleStore inner, int ttl, Clock clock) {
        return new CachedDistributionRuleStore(inner, Caches.<DistributionRule>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<DistributionRule> findDistributionRules(DistributionRuleStore store, DistributionRuleQuery query) {
        return query.apply(store.list());
    }
}
