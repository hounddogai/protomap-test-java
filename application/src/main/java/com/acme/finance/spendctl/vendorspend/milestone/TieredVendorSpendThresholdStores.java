package com.acme.finance.spendctl.vendorspend.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredVendorSpendThresholdStores {
    private TieredVendorSpendThresholdStores() {}

    public static TieredVendorSpendThresholdStore newMemoryTieredVendorSpendThresholdStore() {
        return new MemoryTieredVendorSpendThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredVendorSpendThresholdStore newCachedTieredVendorSpendThresholdStore(TieredVendorSpendThresholdStore inner, int ttl, Clock clock) {
        return new CachedTieredVendorSpendThresholdStore(
                inner,
                Caches.<TieredVendorSpendThreshold>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<TieredVendorSpendThreshold> findTieredVendorSpendThresholds(TieredVendorSpendThresholdStore store, TieredVendorSpendThresholdQuery query) {
        return query.apply(store.list());
    }
}
