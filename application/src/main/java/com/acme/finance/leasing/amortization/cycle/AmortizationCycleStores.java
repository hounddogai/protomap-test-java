package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationCycleStores {
    private AmortizationCycleStores() {}

    public static AmortizationCycleStore newMemoryAmortizationCycleStore() {
        return new MemoryAmortizationCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationCycleStore newCachedAmortizationCycleStore(AmortizationCycleStore inner, int ttl, Clock clock) {
        return new CachedAmortizationCycleStore(inner, Caches.<AmortizationCycle>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<AmortizationCycle> findAmortizationCycles(AmortizationCycleStore store, AmortizationCycleQuery query) {
        return query.apply(store.list());
    }
}
