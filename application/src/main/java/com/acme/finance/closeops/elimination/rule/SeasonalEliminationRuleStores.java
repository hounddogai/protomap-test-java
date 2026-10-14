package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalEliminationRuleStores {
    private SeasonalEliminationRuleStores() {}

    public static SeasonalEliminationRuleStore newMemorySeasonalEliminationRuleStore() {
        return new MemorySeasonalEliminationRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalEliminationRuleStore newCachedSeasonalEliminationRuleStore(SeasonalEliminationRuleStore inner, int ttl, Clock clock) {
        return new CachedSeasonalEliminationRuleStore(
                inner,
                Caches.<SeasonalEliminationRule>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalEliminationRule> findSeasonalEliminationRules(SeasonalEliminationRuleStore store, SeasonalEliminationRuleQuery query) {
        return query.apply(store.list());
    }
}
