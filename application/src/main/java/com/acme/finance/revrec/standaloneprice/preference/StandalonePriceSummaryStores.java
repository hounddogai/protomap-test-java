package com.acme.finance.revrec.standaloneprice.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StandalonePriceSummaryStores {
    private StandalonePriceSummaryStores() {}

    public static StandalonePriceSummaryStore newMemoryStandalonePriceSummaryStore() {
        return new MemoryStandalonePriceSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static StandalonePriceSummaryStore newCachedStandalonePriceSummaryStore(StandalonePriceSummaryStore inner, int ttl, Clock clock) {
        return new CachedStandalonePriceSummaryStore(
                inner,
                Caches.<StandalonePriceSummary>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StandalonePriceSummary> findStandalonePriceSummaries(StandalonePriceSummaryStore store, StandalonePriceSummaryQuery query) {
        return query.apply(store.list());
    }
}
