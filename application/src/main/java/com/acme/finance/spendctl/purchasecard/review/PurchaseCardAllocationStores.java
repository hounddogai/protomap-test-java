package com.acme.finance.spendctl.purchasecard.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardAllocationStores {
    private PurchaseCardAllocationStores() {}

    public static PurchaseCardAllocationStore newMemoryPurchaseCardAllocationStore() {
        return new MemoryPurchaseCardAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardAllocationStore newCachedPurchaseCardAllocationStore(PurchaseCardAllocationStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardAllocationStore(
                inner,
                Caches.<PurchaseCardAllocation>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PurchaseCardAllocation> findPurchaseCardAllocations(PurchaseCardAllocationStore store, PurchaseCardAllocationQuery query) {
        return query.apply(store.list());
    }
}
