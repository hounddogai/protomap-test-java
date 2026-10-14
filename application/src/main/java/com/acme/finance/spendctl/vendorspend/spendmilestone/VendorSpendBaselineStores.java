package com.acme.finance.spendctl.vendorspend.spendmilestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendBaselineStores {
    private VendorSpendBaselineStores() {}

    public static VendorSpendBaselineStore newMemoryVendorSpendBaselineStore() {
        return new MemoryVendorSpendBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendBaselineStore newCachedVendorSpendBaselineStore(VendorSpendBaselineStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendBaselineStore(
                inner,
                Caches.<VendorSpendBaseline>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<VendorSpendBaseline> findVendorSpendBaselines(VendorSpendBaselineStore store, VendorSpendBaselineQuery query) {
        return query.apply(store.list());
    }
}
