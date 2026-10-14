package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendWindowStores {
    private VendorSpendWindowStores() {}

    public static VendorSpendWindowStore newMemoryVendorSpendWindowStore() {
        return new MemoryVendorSpendWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendWindowStore newCachedVendorSpendWindowStore(VendorSpendWindowStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendWindowStore(inner, Caches.<VendorSpendWindow>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<VendorSpendWindow> findVendorSpendWindows(VendorSpendWindowStore store, VendorSpendWindowQuery query) {
        return query.apply(store.list());
    }
}
