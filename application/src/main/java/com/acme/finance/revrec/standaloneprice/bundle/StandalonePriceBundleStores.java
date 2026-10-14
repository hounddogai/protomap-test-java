package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StandalonePriceBundleStores {
    private StandalonePriceBundleStores() {}

    public static StandalonePriceBundleStore newMemoryStandalonePriceBundleStore() {
        return new MemoryStandalonePriceBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static StandalonePriceBundleStore newCachedStandalonePriceBundleStore(StandalonePriceBundleStore inner, int ttl, Clock clock) {
        return new CachedStandalonePriceBundleStore(
                inner,
                Caches.<StandalonePriceBundle>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<StandalonePriceBundle> findStandalonePriceBundles(StandalonePriceBundleStore store, StandalonePriceBundleQuery query) {
        return query.apply(store.list());
    }
}
