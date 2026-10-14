package com.acme.finance.investor.allocation.allocationvariance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictAllocationCycleStores {
    private StrictAllocationCycleStores() {}

    public static StrictAllocationCycleStore newMemoryStrictAllocationCycleStore() {
        return new MemoryStrictAllocationCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictAllocationCycleStore newCachedStrictAllocationCycleStore(StrictAllocationCycleStore inner, int ttl, Clock clock) {
        return new CachedStrictAllocationCycleStore(
                inner,
                Caches.<StrictAllocationCycle>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<StrictAllocationCycle> findStrictAllocationCycles(StrictAllocationCycleStore store, StrictAllocationCycleQuery query) {
        return query.apply(store.list());
    }
}
