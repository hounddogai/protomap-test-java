package com.acme.finance.leasing.amortization.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingAmortizationAdjustmentStores {
    private PendingAmortizationAdjustmentStores() {}

    public static PendingAmortizationAdjustmentStore newMemoryPendingAmortizationAdjustmentStore() {
        return new MemoryPendingAmortizationAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingAmortizationAdjustmentStore newCachedPendingAmortizationAdjustmentStore(PendingAmortizationAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedPendingAmortizationAdjustmentStore(
                inner,
                Caches.<PendingAmortizationAdjustment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingAmortizationAdjustment> findPendingAmortizationAdjustments(PendingAmortizationAdjustmentStore store, PendingAmortizationAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
