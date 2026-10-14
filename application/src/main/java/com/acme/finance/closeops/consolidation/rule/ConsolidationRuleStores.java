package com.acme.finance.closeops.consolidation.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationRuleStores {
    private ConsolidationRuleStores() {}

    public static ConsolidationRuleStore newMemoryConsolidationRuleStore() {
        return new MemoryConsolidationRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationRuleStore newCachedConsolidationRuleStore(ConsolidationRuleStore inner, int ttl, Clock clock) {
        return new CachedConsolidationRuleStore(inner, Caches.<ConsolidationRule>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ConsolidationRule> findConsolidationRules(ConsolidationRuleStore store, ConsolidationRuleQuery query) {
        return query.apply(store.list());
    }
}
