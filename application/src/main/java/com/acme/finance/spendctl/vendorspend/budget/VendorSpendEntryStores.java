package com.acme.finance.spendctl.vendorspend.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendEntryStores {
    private VendorSpendEntryStores() {}

    public static VendorSpendEntryStore newMemoryVendorSpendEntryStore() {
        return new MemoryVendorSpendEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendEntryStore newCachedVendorSpendEntryStore(VendorSpendEntryStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendEntryStore(inner, Caches.<VendorSpendEntry>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<VendorSpendEntry> findVendorSpendEntries(VendorSpendEntryStore store, VendorSpendEntryQuery query) {
        return query.apply(store.list());
    }
}
