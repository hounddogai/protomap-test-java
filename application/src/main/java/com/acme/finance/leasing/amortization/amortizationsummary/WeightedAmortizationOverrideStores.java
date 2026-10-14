package com.acme.finance.leasing.amortization.amortizationsummary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedAmortizationOverrideStores {
    private WeightedAmortizationOverrideStores() {}

    public static WeightedAmortizationOverrideStore newMemoryWeightedAmortizationOverrideStore() {
        return new MemoryWeightedAmortizationOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedAmortizationOverrideStore newCachedWeightedAmortizationOverrideStore(WeightedAmortizationOverrideStore inner, int ttl, Clock clock) {
        return new CachedWeightedAmortizationOverrideStore(
                inner,
                Caches.<WeightedAmortizationOverride>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<WeightedAmortizationOverride> findWeightedAmortizationOverrides(WeightedAmortizationOverrideStore store, WeightedAmortizationOverrideQuery query) {
        return query.apply(store.list());
    }
}
