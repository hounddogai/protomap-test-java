package com.acme.finance.closeops.elimination.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationRuleStores {
    private EliminationRuleStores() {}

    public static EliminationRuleStore newMemoryEliminationRuleStore() {
        return new MemoryEliminationRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationRuleStore newCachedEliminationRuleStore(EliminationRuleStore inner, int ttl, Clock clock) {
        return new CachedEliminationRuleStore(inner, Caches.<EliminationRule>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<EliminationRule> findEliminationRules(EliminationRuleStore store, EliminationRuleQuery query) {
        return query.apply(store.list());
    }
}
