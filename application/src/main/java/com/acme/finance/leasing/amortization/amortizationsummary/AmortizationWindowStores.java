package com.acme.finance.leasing.amortization.amortizationsummary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationWindowStores {
    private AmortizationWindowStores() {}

    public static AmortizationWindowStore newMemoryAmortizationWindowStore() {
        return new MemoryAmortizationWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationWindowStore newCachedAmortizationWindowStore(AmortizationWindowStore inner, int ttl, Clock clock) {
        return new CachedAmortizationWindowStore(inner, Caches.<AmortizationWindow>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<AmortizationWindow> findAmortizationWindows(AmortizationWindowStore store, AmortizationWindowQuery query) {
        return query.apply(store.list());
    }
}
