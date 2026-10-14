package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationMappingStores {
    private AmortizationMappingStores() {}

    public static AmortizationMappingStore newMemoryAmortizationMappingStore() {
        return new MemoryAmortizationMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationMappingStore newCachedAmortizationMappingStore(AmortizationMappingStore inner, int ttl, Clock clock) {
        return new CachedAmortizationMappingStore(
                inner,
                Caches.<AmortizationMapping>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AmortizationMapping> findAmortizationMappings(AmortizationMappingStore store, AmortizationMappingQuery query) {
        return query.apply(store.list());
    }
}
