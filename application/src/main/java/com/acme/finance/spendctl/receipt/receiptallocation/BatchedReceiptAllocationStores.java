package com.acme.finance.spendctl.receipt.receiptallocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedReceiptAllocationStores {
    private BatchedReceiptAllocationStores() {}

    public static BatchedReceiptAllocationStore newMemoryBatchedReceiptAllocationStore() {
        return new MemoryBatchedReceiptAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedReceiptAllocationStore newCachedBatchedReceiptAllocationStore(BatchedReceiptAllocationStore inner, int ttl, Clock clock) {
        return new CachedBatchedReceiptAllocationStore(
                inner,
                Caches.<BatchedReceiptAllocation>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<BatchedReceiptAllocation> findBatchedReceiptAllocations(BatchedReceiptAllocationStore store, BatchedReceiptAllocationQuery query) {
        return query.apply(store.list());
    }
}
