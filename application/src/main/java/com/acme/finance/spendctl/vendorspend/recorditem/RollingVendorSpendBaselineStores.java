package com.acme.finance.spendctl.vendorspend.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingVendorSpendBaselineStores {
    private RollingVendorSpendBaselineStores() {}

    public static RollingVendorSpendBaselineStore newMemoryRollingVendorSpendBaselineStore() {
        return new MemoryRollingVendorSpendBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingVendorSpendBaselineStore newCachedRollingVendorSpendBaselineStore(RollingVendorSpendBaselineStore inner, int ttl, Clock clock) {
        return new CachedRollingVendorSpendBaselineStore(
                inner,
                Caches.<RollingVendorSpendBaseline>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RollingVendorSpendBaseline> findRollingVendorSpendBaselines(RollingVendorSpendBaselineStore store, RollingVendorSpendBaselineQuery query) {
        return query.apply(store.list());
    }
}
