package com.acme.finance.leasing.amortization.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationVarianceStores {
    private AmortizationVarianceStores() {}

    public static AmortizationVarianceStore newMemoryAmortizationVarianceStore() {
        return new MemoryAmortizationVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationVarianceStore newCachedAmortizationVarianceStore(AmortizationVarianceStore inner, int ttl, Clock clock) {
        return new CachedAmortizationVarianceStore(
                inner,
                Caches.<AmortizationVariance>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AmortizationVariance> findAmortizationVariances(AmortizationVarianceStore store, AmortizationVarianceQuery query) {
        return query.apply(store.list());
    }
}
