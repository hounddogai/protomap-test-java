package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryAmortizationCycleStores {
    private PrimaryAmortizationCycleStores() {}

    public static PrimaryAmortizationCycleStore newMemoryPrimaryAmortizationCycleStore() {
        return new MemoryPrimaryAmortizationCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryAmortizationCycleStore newCachedPrimaryAmortizationCycleStore(PrimaryAmortizationCycleStore inner, int ttl, Clock clock) {
        return new CachedPrimaryAmortizationCycleStore(
                inner,
                Caches.<PrimaryAmortizationCycle>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryAmortizationCycle> findPrimaryAmortizationCycles(PrimaryAmortizationCycleStore store, PrimaryAmortizationCycleQuery query) {
        return query.apply(store.list());
    }
}
