package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationTierStores {
    private AmortizationTierStores() {}

    public static AmortizationTierStore newMemoryAmortizationTierStore() {
        return new MemoryAmortizationTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationTierStore newCachedAmortizationTierStore(AmortizationTierStore inner, int ttl, Clock clock) {
        return new CachedAmortizationTierStore(inner, Caches.<AmortizationTier>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<AmortizationTier> findAmortizationTiers(AmortizationTierStore store, AmortizationTierQuery query) {
        return query.apply(store.list());
    }
}
