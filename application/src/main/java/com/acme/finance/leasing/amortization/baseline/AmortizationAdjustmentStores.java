package com.acme.finance.leasing.amortization.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationAdjustmentStores {
    private AmortizationAdjustmentStores() {}

    public static AmortizationAdjustmentStore newMemoryAmortizationAdjustmentStore() {
        return new MemoryAmortizationAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationAdjustmentStore newCachedAmortizationAdjustmentStore(AmortizationAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedAmortizationAdjustmentStore(
                inner,
                Caches.<AmortizationAdjustment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<AmortizationAdjustment> findAmortizationAdjustments(AmortizationAdjustmentStore store, AmortizationAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
