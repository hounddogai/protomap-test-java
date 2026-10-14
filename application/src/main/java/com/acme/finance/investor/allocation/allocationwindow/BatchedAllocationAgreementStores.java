package com.acme.finance.investor.allocation.allocationwindow;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedAllocationAgreementStores {
    private BatchedAllocationAgreementStores() {}

    public static BatchedAllocationAgreementStore newMemoryBatchedAllocationAgreementStore() {
        return new MemoryBatchedAllocationAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedAllocationAgreementStore newCachedBatchedAllocationAgreementStore(BatchedAllocationAgreementStore inner, int ttl, Clock clock) {
        return new CachedBatchedAllocationAgreementStore(
                inner,
                Caches.<BatchedAllocationAgreement>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<BatchedAllocationAgreement> findBatchedAllocationAgreements(BatchedAllocationAgreementStore store, BatchedAllocationAgreementQuery query) {
        return query.apply(store.list());
    }
}
