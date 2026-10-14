package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalConsolidationRollupStores {
    private GlobalConsolidationRollupStores() {}

    public static GlobalConsolidationRollupStore newMemoryGlobalConsolidationRollupStore() {
        return new MemoryGlobalConsolidationRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalConsolidationRollupStore newCachedGlobalConsolidationRollupStore(GlobalConsolidationRollupStore inner, int ttl, Clock clock) {
        return new CachedGlobalConsolidationRollupStore(
                inner,
                Caches.<GlobalConsolidationRollup>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<GlobalConsolidationRollup> findGlobalConsolidationRollups(GlobalConsolidationRollupStore store, GlobalConsolidationRollupQuery query) {
        return query.apply(store.list());
    }
}
