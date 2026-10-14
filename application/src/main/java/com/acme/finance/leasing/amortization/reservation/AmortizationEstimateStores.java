package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationEstimateStores {
    private AmortizationEstimateStores() {}

    public static AmortizationEstimateStore newMemoryAmortizationEstimateStore() {
        return new MemoryAmortizationEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationEstimateStore newCachedAmortizationEstimateStore(AmortizationEstimateStore inner, int ttl, Clock clock) {
        return new CachedAmortizationEstimateStore(
                inner,
                Caches.<AmortizationEstimate>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AmortizationEstimate> findAmortizationEstimates(AmortizationEstimateStore store, AmortizationEstimateQuery query) {
        return query.apply(store.list());
    }
}
