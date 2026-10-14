package com.acme.finance.revrec.contract.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalContractAllocationStores {
    private SeasonalContractAllocationStores() {}

    public static SeasonalContractAllocationStore newMemorySeasonalContractAllocationStore() {
        return new MemorySeasonalContractAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalContractAllocationStore newCachedSeasonalContractAllocationStore(SeasonalContractAllocationStore inner, int ttl, Clock clock) {
        return new CachedSeasonalContractAllocationStore(
                inner,
                Caches.<SeasonalContractAllocation>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalContractAllocation> findSeasonalContractAllocations(SeasonalContractAllocationStore store, SeasonalContractAllocationQuery query) {
        return query.apply(store.list());
    }
}
