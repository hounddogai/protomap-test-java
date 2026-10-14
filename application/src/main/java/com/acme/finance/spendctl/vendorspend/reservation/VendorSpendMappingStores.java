package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendMappingStores {
    private VendorSpendMappingStores() {}

    public static VendorSpendMappingStore newMemoryVendorSpendMappingStore() {
        return new MemoryVendorSpendMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendMappingStore newCachedVendorSpendMappingStore(VendorSpendMappingStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendMappingStore(inner, Caches.<VendorSpendMapping>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<VendorSpendMapping> findVendorSpendMappings(VendorSpendMappingStore store, VendorSpendMappingQuery query) {
        return query.apply(store.list());
    }
}
