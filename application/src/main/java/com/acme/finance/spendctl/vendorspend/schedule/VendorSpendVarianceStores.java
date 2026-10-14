package com.acme.finance.spendctl.vendorspend.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendVarianceStores {
    private VendorSpendVarianceStores() {}

    public static VendorSpendVarianceStore newMemoryVendorSpendVarianceStore() {
        return new MemoryVendorSpendVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendVarianceStore newCachedVendorSpendVarianceStore(VendorSpendVarianceStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendVarianceStore(
                inner,
                Caches.<VendorSpendVariance>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<VendorSpendVariance> findVendorSpendVariances(VendorSpendVarianceStore store, VendorSpendVarianceQuery query) {
        return query.apply(store.list());
    }
}
