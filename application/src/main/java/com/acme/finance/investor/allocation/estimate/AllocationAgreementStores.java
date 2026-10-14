package com.acme.finance.investor.allocation.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationAgreementStores {
    private AllocationAgreementStores() {}

    public static AllocationAgreementStore newMemoryAllocationAgreementStore() {
        return new MemoryAllocationAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationAgreementStore newCachedAllocationAgreementStore(AllocationAgreementStore inner, int ttl, Clock clock) {
        return new CachedAllocationAgreementStore(
                inner,
                Caches.<AllocationAgreement>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<AllocationAgreement> findAllocationAgreements(AllocationAgreementStore store, AllocationAgreementQuery query) {
        return query.apply(store.list());
    }
}
