package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultAmortizationCycleStores {
    private DefaultAmortizationCycleStores() {}

    public static DefaultAmortizationCycleStore newMemoryDefaultAmortizationCycleStore() {
        return new MemoryDefaultAmortizationCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultAmortizationCycleStore newCachedDefaultAmortizationCycleStore(DefaultAmortizationCycleStore inner, int ttl, Clock clock) {
        return new CachedDefaultAmortizationCycleStore(
                inner,
                Caches.<DefaultAmortizationCycle>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<DefaultAmortizationCycle> findDefaultAmortizationCycles(DefaultAmortizationCycleStore store, DefaultAmortizationCycleQuery query) {
        return query.apply(store.list());
    }
}
