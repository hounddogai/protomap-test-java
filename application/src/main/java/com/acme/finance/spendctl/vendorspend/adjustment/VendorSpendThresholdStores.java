package com.acme.finance.spendctl.vendorspend.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendThresholdStores {
    private VendorSpendThresholdStores() {}

    public static VendorSpendThresholdStore newMemoryVendorSpendThresholdStore() {
        return new MemoryVendorSpendThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendThresholdStore newCachedVendorSpendThresholdStore(VendorSpendThresholdStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendThresholdStore(
                inner,
                Caches.<VendorSpendThreshold>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<VendorSpendThreshold> findVendorSpendThresholds(VendorSpendThresholdStore store, VendorSpendThresholdQuery query) {
        return query.apply(store.list());
    }
}
