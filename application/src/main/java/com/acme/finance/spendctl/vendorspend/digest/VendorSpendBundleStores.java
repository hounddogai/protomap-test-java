package com.acme.finance.spendctl.vendorspend.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendBundleStores {
    private VendorSpendBundleStores() {}

    public static VendorSpendBundleStore newMemoryVendorSpendBundleStore() {
        return new MemoryVendorSpendBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendBundleStore newCachedVendorSpendBundleStore(VendorSpendBundleStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendBundleStore(inner, Caches.<VendorSpendBundle>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<VendorSpendBundle> findVendorSpendBundles(VendorSpendBundleStore store, VendorSpendBundleQuery query) {
        return query.apply(store.list());
    }
}
