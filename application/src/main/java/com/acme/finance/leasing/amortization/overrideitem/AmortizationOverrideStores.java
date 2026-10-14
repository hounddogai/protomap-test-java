package com.acme.finance.leasing.amortization.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationOverrideStores {
    private AmortizationOverrideStores() {}

    public static AmortizationOverrideStore newMemoryAmortizationOverrideStore() {
        return new MemoryAmortizationOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationOverrideStore newCachedAmortizationOverrideStore(AmortizationOverrideStore inner, int ttl, Clock clock) {
        return new CachedAmortizationOverrideStore(
                inner,
                Caches.<AmortizationOverride>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<AmortizationOverride> findAmortizationOverrides(AmortizationOverrideStore store, AmortizationOverrideQuery query) {
        return query.apply(store.list());
    }
}
