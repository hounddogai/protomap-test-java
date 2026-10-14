package com.acme.finance.leasing.amortization.amortizationoverride;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryAmortizationOverrideStores {
    private PrimaryAmortizationOverrideStores() {}

    public static PrimaryAmortizationOverrideStore newMemoryPrimaryAmortizationOverrideStore() {
        return new MemoryPrimaryAmortizationOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryAmortizationOverrideStore newCachedPrimaryAmortizationOverrideStore(PrimaryAmortizationOverrideStore inner, int ttl, Clock clock) {
        return new CachedPrimaryAmortizationOverrideStore(
                inner,
                Caches.<PrimaryAmortizationOverride>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryAmortizationOverride> findPrimaryAmortizationOverrides(PrimaryAmortizationOverrideStore store, PrimaryAmortizationOverrideQuery query) {
        return query.apply(store.list());
    }
}
