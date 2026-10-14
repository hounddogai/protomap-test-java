package com.acme.finance.closeops.consolidation.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalConsolidationRollupStores {
    private SeasonalConsolidationRollupStores() {}

    public static SeasonalConsolidationRollupStore newMemorySeasonalConsolidationRollupStore() {
        return new MemorySeasonalConsolidationRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalConsolidationRollupStore newCachedSeasonalConsolidationRollupStore(SeasonalConsolidationRollupStore inner, int ttl, Clock clock) {
        return new CachedSeasonalConsolidationRollupStore(
                inner,
                Caches.<SeasonalConsolidationRollup>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalConsolidationRollup> findSeasonalConsolidationRollups(SeasonalConsolidationRollupStore store, SeasonalConsolidationRollupQuery query) {
        return query.apply(store.list());
    }
}
