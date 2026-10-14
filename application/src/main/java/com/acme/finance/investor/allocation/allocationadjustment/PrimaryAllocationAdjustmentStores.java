package com.acme.finance.investor.allocation.allocationadjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryAllocationAdjustmentStores {
    private PrimaryAllocationAdjustmentStores() {}

    public static PrimaryAllocationAdjustmentStore newMemoryPrimaryAllocationAdjustmentStore() {
        return new MemoryPrimaryAllocationAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryAllocationAdjustmentStore newCachedPrimaryAllocationAdjustmentStore(PrimaryAllocationAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedPrimaryAllocationAdjustmentStore(
                inner,
                Caches.<PrimaryAllocationAdjustment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryAllocationAdjustment> findPrimaryAllocationAdjustments(PrimaryAllocationAdjustmentStore store, PrimaryAllocationAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
