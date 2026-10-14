package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedFilingAllocationStores {
    private CappedFilingAllocationStores() {}

    public static CappedFilingAllocationStore newMemoryCappedFilingAllocationStore() {
        return new MemoryCappedFilingAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedFilingAllocationStore newCachedCappedFilingAllocationStore(CappedFilingAllocationStore inner, int ttl, Clock clock) {
        return new CachedCappedFilingAllocationStore(
                inner,
                Caches.<CappedFilingAllocation>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<CappedFilingAllocation> findCappedFilingAllocations(CappedFilingAllocationStore store, CappedFilingAllocationQuery query) {
        return query.apply(store.list());
    }
}
