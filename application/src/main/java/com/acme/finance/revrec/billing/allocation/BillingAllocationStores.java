package com.acme.finance.revrec.billing.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingAllocationStores {
    private BillingAllocationStores() {}

    public static BillingAllocationStore newMemoryBillingAllocationStore() {
        return new MemoryBillingAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingAllocationStore newCachedBillingAllocationStore(BillingAllocationStore inner, int ttl, Clock clock) {
        return new CachedBillingAllocationStore(inner, Caches.<BillingAllocation>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<BillingAllocation> findBillingAllocations(BillingAllocationStore store, BillingAllocationQuery query) {
        return query.apply(store.list());
    }
}
