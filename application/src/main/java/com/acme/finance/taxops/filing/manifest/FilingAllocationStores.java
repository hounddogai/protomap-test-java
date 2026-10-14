package com.acme.finance.taxops.filing.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingAllocationStores {
    private FilingAllocationStores() {}

    public static FilingAllocationStore newMemoryFilingAllocationStore() {
        return new MemoryFilingAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingAllocationStore newCachedFilingAllocationStore(FilingAllocationStore inner, int ttl, Clock clock) {
        return new CachedFilingAllocationStore(inner, Caches.<FilingAllocation>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<FilingAllocation> findFilingAllocations(FilingAllocationStore store, FilingAllocationQuery query) {
        return query.apply(store.list());
    }
}
