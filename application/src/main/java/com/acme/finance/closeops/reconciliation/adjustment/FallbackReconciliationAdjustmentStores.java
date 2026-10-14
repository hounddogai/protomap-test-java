package com.acme.finance.closeops.reconciliation.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackReconciliationAdjustmentStores {
    private FallbackReconciliationAdjustmentStores() {}

    public static FallbackReconciliationAdjustmentStore newMemoryFallbackReconciliationAdjustmentStore() {
        return new MemoryFallbackReconciliationAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackReconciliationAdjustmentStore newCachedFallbackReconciliationAdjustmentStore(FallbackReconciliationAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedFallbackReconciliationAdjustmentStore(
                inner,
                Caches.<FallbackReconciliationAdjustment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<FallbackReconciliationAdjustment> findFallbackReconciliationAdjustments(FallbackReconciliationAdjustmentStore store, FallbackReconciliationAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
