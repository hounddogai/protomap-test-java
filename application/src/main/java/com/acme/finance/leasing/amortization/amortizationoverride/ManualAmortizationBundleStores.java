package com.acme.finance.leasing.amortization.amortizationoverride;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualAmortizationBundleStores {
    private ManualAmortizationBundleStores() {}

    public static ManualAmortizationBundleStore newMemoryManualAmortizationBundleStore() {
        return new MemoryManualAmortizationBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualAmortizationBundleStore newCachedManualAmortizationBundleStore(ManualAmortizationBundleStore inner, int ttl, Clock clock) {
        return new CachedManualAmortizationBundleStore(
                inner,
                Caches.<ManualAmortizationBundle>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ManualAmortizationBundle> findManualAmortizationBundles(ManualAmortizationBundleStore store, ManualAmortizationBundleQuery query) {
        return query.apply(store.list());
    }
}
