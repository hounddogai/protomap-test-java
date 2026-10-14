package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingReceiptAllocationStores {
    private PendingReceiptAllocationStores() {}

    public static PendingReceiptAllocationStore newMemoryPendingReceiptAllocationStore() {
        return new MemoryPendingReceiptAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingReceiptAllocationStore newCachedPendingReceiptAllocationStore(PendingReceiptAllocationStore inner, int ttl, Clock clock) {
        return new CachedPendingReceiptAllocationStore(
                inner,
                Caches.<PendingReceiptAllocation>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingReceiptAllocation> findPendingReceiptAllocations(PendingReceiptAllocationStore store, PendingReceiptAllocationQuery query) {
        return query.apply(store.list());
    }
}
