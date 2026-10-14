package com.acme.finance.closeops.periodclose.closeestimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalPeriodCloseBatchStores {
    private SeasonalPeriodCloseBatchStores() {}

    public static SeasonalPeriodCloseBatchStore newMemorySeasonalPeriodCloseBatchStore() {
        return new MemorySeasonalPeriodCloseBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalPeriodCloseBatchStore newCachedSeasonalPeriodCloseBatchStore(SeasonalPeriodCloseBatchStore inner, int ttl, Clock clock) {
        return new CachedSeasonalPeriodCloseBatchStore(
                inner,
                Caches.<SeasonalPeriodCloseBatch>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalPeriodCloseBatch> findSeasonalPeriodCloseBatches(SeasonalPeriodCloseBatchStore store, SeasonalPeriodCloseBatchQuery query) {
        return query.apply(store.list());
    }
}
