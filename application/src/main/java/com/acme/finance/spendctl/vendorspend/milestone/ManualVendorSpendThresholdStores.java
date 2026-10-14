package com.acme.finance.spendctl.vendorspend.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualVendorSpendThresholdStores {
    private ManualVendorSpendThresholdStores() {}

    public static ManualVendorSpendThresholdStore newMemoryManualVendorSpendThresholdStore() {
        return new MemoryManualVendorSpendThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualVendorSpendThresholdStore newCachedManualVendorSpendThresholdStore(ManualVendorSpendThresholdStore inner, int ttl, Clock clock) {
        return new CachedManualVendorSpendThresholdStore(
                inner,
                Caches.<ManualVendorSpendThreshold>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ManualVendorSpendThreshold> findManualVendorSpendThresholds(ManualVendorSpendThresholdStore store, ManualVendorSpendThresholdQuery query) {
        return query.apply(store.list());
    }
}
