package com.acme.finance.spendctl.vendorspend.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendGroupStores {
    private VendorSpendGroupStores() {}

    public static VendorSpendGroupStore newMemoryVendorSpendGroupStore() {
        return new MemoryVendorSpendGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendGroupStore newCachedVendorSpendGroupStore(VendorSpendGroupStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendGroupStore(inner, Caches.<VendorSpendGroup>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<VendorSpendGroup> findVendorSpendGroups(VendorSpendGroupStore store, VendorSpendGroupQuery query) {
        return query.apply(store.list());
    }
}
