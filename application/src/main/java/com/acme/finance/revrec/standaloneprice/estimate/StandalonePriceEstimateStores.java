package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StandalonePriceEstimateStores {
    private StandalonePriceEstimateStores() {}

    public static StandalonePriceEstimateStore newMemoryStandalonePriceEstimateStore() {
        return new MemoryStandalonePriceEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static StandalonePriceEstimateStore newCachedStandalonePriceEstimateStore(StandalonePriceEstimateStore inner, int ttl, Clock clock) {
        return new CachedStandalonePriceEstimateStore(
                inner,
                Caches.<StandalonePriceEstimate>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StandalonePriceEstimate> findStandalonePriceEstimates(StandalonePriceEstimateStore store, StandalonePriceEstimateQuery query) {
        return query.apply(store.list());
    }
}
