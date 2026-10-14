package com.acme.finance.leasing.amortization.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationAllocationStores {
    private AmortizationAllocationStores() {}

    public static AmortizationAllocationStore newMemoryAmortizationAllocationStore() {
        return new MemoryAmortizationAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationAllocationStore newCachedAmortizationAllocationStore(AmortizationAllocationStore inner, int ttl, Clock clock) {
        return new CachedAmortizationAllocationStore(
                inner,
                Caches.<AmortizationAllocation>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<AmortizationAllocation> findAmortizationAllocations(AmortizationAllocationStore store, AmortizationAllocationQuery query) {
        return query.apply(store.list());
    }
}
