package com.acme.finance.spendctl.vendorspend.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendAdjustmentStores {
    private VendorSpendAdjustmentStores() {}

    public static VendorSpendAdjustmentStore newMemoryVendorSpendAdjustmentStore() {
        return new MemoryVendorSpendAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendAdjustmentStore newCachedVendorSpendAdjustmentStore(VendorSpendAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendAdjustmentStore(
                inner,
                Caches.<VendorSpendAdjustment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<VendorSpendAdjustment> findVendorSpendAdjustments(VendorSpendAdjustmentStore store, VendorSpendAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
