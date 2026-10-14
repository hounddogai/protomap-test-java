package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualVendorSpendVarianceStores {
    private ManualVendorSpendVarianceStores() {}

    public static ManualVendorSpendVarianceStore newMemoryManualVendorSpendVarianceStore() {
        return new MemoryManualVendorSpendVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualVendorSpendVarianceStore newCachedManualVendorSpendVarianceStore(ManualVendorSpendVarianceStore inner, int ttl, Clock clock) {
        return new CachedManualVendorSpendVarianceStore(
                inner,
                Caches.<ManualVendorSpendVariance>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ManualVendorSpendVariance> findManualVendorSpendVariances(ManualVendorSpendVarianceStore store, ManualVendorSpendVarianceQuery query) {
        return query.apply(store.list());
    }
}
