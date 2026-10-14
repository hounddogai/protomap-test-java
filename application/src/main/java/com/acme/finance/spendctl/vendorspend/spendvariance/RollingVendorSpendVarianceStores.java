package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingVendorSpendVarianceStores {
    private RollingVendorSpendVarianceStores() {}

    public static RollingVendorSpendVarianceStore newMemoryRollingVendorSpendVarianceStore() {
        return new MemoryRollingVendorSpendVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingVendorSpendVarianceStore newCachedRollingVendorSpendVarianceStore(RollingVendorSpendVarianceStore inner, int ttl, Clock clock) {
        return new CachedRollingVendorSpendVarianceStore(
                inner,
                Caches.<RollingVendorSpendVariance>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RollingVendorSpendVariance> findRollingVendorSpendVariances(RollingVendorSpendVarianceStore store, RollingVendorSpendVarianceQuery query) {
        return query.apply(store.list());
    }
}
