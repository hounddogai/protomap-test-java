package com.acme.finance.revrec.standaloneprice.pricewindow;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictStandalonePriceVarianceStores {
    private StrictStandalonePriceVarianceStores() {}

    public static StrictStandalonePriceVarianceStore newMemoryStrictStandalonePriceVarianceStore() {
        return new MemoryStrictStandalonePriceVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictStandalonePriceVarianceStore newCachedStrictStandalonePriceVarianceStore(StrictStandalonePriceVarianceStore inner, int ttl, Clock clock) {
        return new CachedStrictStandalonePriceVarianceStore(
                inner,
                Caches.<StrictStandalonePriceVariance>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<StrictStandalonePriceVariance> findStrictStandalonePriceVariances(StrictStandalonePriceVarianceStore store, StrictStandalonePriceVarianceQuery query) {
        return query.apply(store.list());
    }
}
