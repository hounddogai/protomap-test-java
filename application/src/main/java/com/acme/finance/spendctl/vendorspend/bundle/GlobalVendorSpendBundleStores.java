package com.acme.finance.spendctl.vendorspend.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalVendorSpendBundleStores {
    private GlobalVendorSpendBundleStores() {}

    public static GlobalVendorSpendBundleStore newMemoryGlobalVendorSpendBundleStore() {
        return new MemoryGlobalVendorSpendBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalVendorSpendBundleStore newCachedGlobalVendorSpendBundleStore(GlobalVendorSpendBundleStore inner, int ttl, Clock clock) {
        return new CachedGlobalVendorSpendBundleStore(
                inner,
                Caches.<GlobalVendorSpendBundle>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<GlobalVendorSpendBundle> findGlobalVendorSpendBundles(GlobalVendorSpendBundleStore store, GlobalVendorSpendBundleQuery query) {
        return query.apply(store.list());
    }
}
