package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StandalonePriceSegmentStores {
    private StandalonePriceSegmentStores() {}

    public static StandalonePriceSegmentStore newMemoryStandalonePriceSegmentStore() {
        return new MemoryStandalonePriceSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static StandalonePriceSegmentStore newCachedStandalonePriceSegmentStore(StandalonePriceSegmentStore inner, int ttl, Clock clock) {
        return new CachedStandalonePriceSegmentStore(
                inner,
                Caches.<StandalonePriceSegment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StandalonePriceSegment> findStandalonePriceSegments(StandalonePriceSegmentStore store, StandalonePriceSegmentQuery query) {
        return query.apply(store.list());
    }
}
