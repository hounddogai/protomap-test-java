package com.acme.finance.taxops.taxlot.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedTaxLotAllocationStores {
    private BatchedTaxLotAllocationStores() {}

    public static BatchedTaxLotAllocationStore newMemoryBatchedTaxLotAllocationStore() {
        return new MemoryBatchedTaxLotAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedTaxLotAllocationStore newCachedBatchedTaxLotAllocationStore(BatchedTaxLotAllocationStore inner, int ttl, Clock clock) {
        return new CachedBatchedTaxLotAllocationStore(
                inner,
                Caches.<BatchedTaxLotAllocation>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<BatchedTaxLotAllocation> findBatchedTaxLotAllocations(BatchedTaxLotAllocationStore store, BatchedTaxLotAllocationQuery query) {
        return query.apply(store.list());
    }
}
