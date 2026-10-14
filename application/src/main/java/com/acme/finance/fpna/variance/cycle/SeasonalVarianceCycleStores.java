package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalVarianceCycleStores {
    private SeasonalVarianceCycleStores() {}

    public static SeasonalVarianceCycleStore newMemorySeasonalVarianceCycleStore() {
        return new MemorySeasonalVarianceCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalVarianceCycleStore newCachedSeasonalVarianceCycleStore(SeasonalVarianceCycleStore inner, int ttl, Clock clock) {
        return new CachedSeasonalVarianceCycleStore(
                inner,
                Caches.<SeasonalVarianceCycle>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalVarianceCycle> findSeasonalVarianceCycles(SeasonalVarianceCycleStore store, SeasonalVarianceCycleQuery query) {
        return query.apply(store.list());
    }
}
