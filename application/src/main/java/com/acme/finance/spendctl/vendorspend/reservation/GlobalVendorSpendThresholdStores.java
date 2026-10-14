package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalVendorSpendThresholdStores {
    private GlobalVendorSpendThresholdStores() {}

    public static GlobalVendorSpendThresholdStore newMemoryGlobalVendorSpendThresholdStore() {
        return new MemoryGlobalVendorSpendThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalVendorSpendThresholdStore newCachedGlobalVendorSpendThresholdStore(GlobalVendorSpendThresholdStore inner, int ttl, Clock clock) {
        return new CachedGlobalVendorSpendThresholdStore(
                inner,
                Caches.<GlobalVendorSpendThreshold>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<GlobalVendorSpendThreshold> findGlobalVendorSpendThresholds(GlobalVendorSpendThresholdStore store, GlobalVendorSpendThresholdQuery query) {
        return query.apply(store.list());
    }
}
