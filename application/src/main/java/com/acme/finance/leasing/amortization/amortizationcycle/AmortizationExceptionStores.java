package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationExceptionStores {
    private AmortizationExceptionStores() {}

    public static AmortizationExceptionStore newMemoryAmortizationExceptionStore() {
        return new MemoryAmortizationExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationExceptionStore newCachedAmortizationExceptionStore(AmortizationExceptionStore inner, int ttl, Clock clock) {
        return new CachedAmortizationExceptionStore(
                inner,
                Caches.<AmortizationException>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<AmortizationException> findAmortizationExceptions(AmortizationExceptionStore store, AmortizationExceptionQuery query) {
        return query.apply(store.list());
    }
}
