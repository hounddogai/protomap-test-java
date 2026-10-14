package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalStatutoryReturnBundleStores {
    private SeasonalStatutoryReturnBundleStores() {}

    public static SeasonalStatutoryReturnBundleStore newMemorySeasonalStatutoryReturnBundleStore() {
        return new MemorySeasonalStatutoryReturnBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalStatutoryReturnBundleStore newCachedSeasonalStatutoryReturnBundleStore(SeasonalStatutoryReturnBundleStore inner, int ttl, Clock clock) {
        return new CachedSeasonalStatutoryReturnBundleStore(
                inner,
                Caches.<SeasonalStatutoryReturnBundle>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalStatutoryReturnBundle> findSeasonalStatutoryReturnBundles(SeasonalStatutoryReturnBundleStore store, SeasonalStatutoryReturnBundleQuery query) {
        return query.apply(store.list());
    }
}
