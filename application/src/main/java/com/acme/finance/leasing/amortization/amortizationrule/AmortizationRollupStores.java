package com.acme.finance.leasing.amortization.amortizationrule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationRollupStores {
    private AmortizationRollupStores() {}

    public static AmortizationRollupStore newMemoryAmortizationRollupStore() {
        return new MemoryAmortizationRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationRollupStore newCachedAmortizationRollupStore(AmortizationRollupStore inner, int ttl, Clock clock) {
        return new CachedAmortizationRollupStore(inner, Caches.<AmortizationRollup>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<AmortizationRollup> findAmortizationRollups(AmortizationRollupStore store, AmortizationRollupQuery query) {
        return query.apply(store.list());
    }
}
