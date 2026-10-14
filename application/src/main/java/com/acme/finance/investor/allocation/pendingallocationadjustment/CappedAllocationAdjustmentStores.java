package com.acme.finance.investor.allocation.pendingallocationadjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedAllocationAdjustmentStores {
    private CappedAllocationAdjustmentStores() {}

    public static CappedAllocationAdjustmentStore newMemoryCappedAllocationAdjustmentStore() {
        return new MemoryCappedAllocationAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedAllocationAdjustmentStore newCachedCappedAllocationAdjustmentStore(CappedAllocationAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedCappedAllocationAdjustmentStore(
                inner,
                Caches.<CappedAllocationAdjustment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<CappedAllocationAdjustment> findCappedAllocationAdjustments(CappedAllocationAdjustmentStore store, CappedAllocationAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
