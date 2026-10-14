package com.acme.finance.fpna.driver.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalDriverVarianceStores {
    private SeasonalDriverVarianceStores() {}

    public static SeasonalDriverVarianceStore newMemorySeasonalDriverVarianceStore() {
        return new MemorySeasonalDriverVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalDriverVarianceStore newCachedSeasonalDriverVarianceStore(SeasonalDriverVarianceStore inner, int ttl, Clock clock) {
        return new CachedSeasonalDriverVarianceStore(
                inner,
                Caches.<SeasonalDriverVariance>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalDriverVariance> findSeasonalDriverVariances(SeasonalDriverVarianceStore store, SeasonalDriverVarianceQuery query) {
        return query.apply(store.list());
    }
}
