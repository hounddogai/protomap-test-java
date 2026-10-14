package com.acme.finance.taxops.taxreturn.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnAllocationStores {
    private TaxReturnAllocationStores() {}

    public static TaxReturnAllocationStore newMemoryTaxReturnAllocationStore() {
        return new MemoryTaxReturnAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnAllocationStore newCachedTaxReturnAllocationStore(TaxReturnAllocationStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnAllocationStore(
                inner,
                Caches.<TaxReturnAllocation>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<TaxReturnAllocation> findTaxReturnAllocations(TaxReturnAllocationStore store, TaxReturnAllocationQuery query) {
        return query.apply(store.list());
    }
}
