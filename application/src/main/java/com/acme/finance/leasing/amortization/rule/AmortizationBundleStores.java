package com.acme.finance.leasing.amortization.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationBundleStores {
    private AmortizationBundleStores() {}

    public static AmortizationBundleStore newMemoryAmortizationBundleStore() {
        return new MemoryAmortizationBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationBundleStore newCachedAmortizationBundleStore(AmortizationBundleStore inner, int ttl, Clock clock) {
        return new CachedAmortizationBundleStore(inner, Caches.<AmortizationBundle>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<AmortizationBundle> findAmortizationBundles(AmortizationBundleStore store, AmortizationBundleQuery query) {
        return query.apply(store.list());
    }
}
