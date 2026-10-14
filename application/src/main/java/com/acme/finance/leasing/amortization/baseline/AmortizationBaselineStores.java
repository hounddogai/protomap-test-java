package com.acme.finance.leasing.amortization.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationBaselineStores {
    private AmortizationBaselineStores() {}

    public static AmortizationBaselineStore newMemoryAmortizationBaselineStore() {
        return new MemoryAmortizationBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationBaselineStore newCachedAmortizationBaselineStore(AmortizationBaselineStore inner, int ttl, Clock clock) {
        return new CachedAmortizationBaselineStore(
                inner,
                Caches.<AmortizationBaseline>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<AmortizationBaseline> findAmortizationBaselines(AmortizationBaselineStore store, AmortizationBaselineQuery query) {
        return query.apply(store.list());
    }
}
