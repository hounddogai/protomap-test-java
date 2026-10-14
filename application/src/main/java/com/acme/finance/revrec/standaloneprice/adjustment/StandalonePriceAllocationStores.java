package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StandalonePriceAllocationStores {
    private StandalonePriceAllocationStores() {}

    public static StandalonePriceAllocationStore newMemoryStandalonePriceAllocationStore() {
        return new MemoryStandalonePriceAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static StandalonePriceAllocationStore newCachedStandalonePriceAllocationStore(StandalonePriceAllocationStore inner, int ttl, Clock clock) {
        return new CachedStandalonePriceAllocationStore(
                inner,
                Caches.<StandalonePriceAllocation>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StandalonePriceAllocation> findStandalonePriceAllocations(StandalonePriceAllocationStore store, StandalonePriceAllocationQuery query) {
        return query.apply(store.list());
    }
}
