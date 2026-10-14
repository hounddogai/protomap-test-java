package com.acme.finance.spendctl.receipt.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptAllocationStores {
    private ReceiptAllocationStores() {}

    public static ReceiptAllocationStore newMemoryReceiptAllocationStore() {
        return new MemoryReceiptAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptAllocationStore newCachedReceiptAllocationStore(ReceiptAllocationStore inner, int ttl, Clock clock) {
        return new CachedReceiptAllocationStore(inner, Caches.<ReceiptAllocation>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ReceiptAllocation> findReceiptAllocations(ReceiptAllocationStore store, ReceiptAllocationQuery query) {
        return query.apply(store.list());
    }
}
