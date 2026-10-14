package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredConsolidationRuleStores {
    private TieredConsolidationRuleStores() {}

    public static TieredConsolidationRuleStore newMemoryTieredConsolidationRuleStore() {
        return new MemoryTieredConsolidationRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredConsolidationRuleStore newCachedTieredConsolidationRuleStore(TieredConsolidationRuleStore inner, int ttl, Clock clock) {
        return new CachedTieredConsolidationRuleStore(
                inner,
                Caches.<TieredConsolidationRule>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<TieredConsolidationRule> findTieredConsolidationRules(TieredConsolidationRuleStore store, TieredConsolidationRuleQuery query) {
        return query.apply(store.list());
    }
}
