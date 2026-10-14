package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendRollupStores {
    private VendorSpendRollupStores() {}

    public static VendorSpendRollupStore newMemoryVendorSpendRollupStore() {
        return new MemoryVendorSpendRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendRollupStore newCachedVendorSpendRollupStore(VendorSpendRollupStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendRollupStore(inner, Caches.<VendorSpendRollup>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<VendorSpendRollup> findVendorSpendRollups(VendorSpendRollupStore store, VendorSpendRollupQuery query) {
        return query.apply(store.list());
    }
}
