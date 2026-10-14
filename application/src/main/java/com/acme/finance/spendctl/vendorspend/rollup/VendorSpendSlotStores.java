package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendSlotStores {
    private VendorSpendSlotStores() {}

    public static VendorSpendSlotStore newMemoryVendorSpendSlotStore() {
        return new MemoryVendorSpendSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendSlotStore newCachedVendorSpendSlotStore(VendorSpendSlotStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendSlotStore(inner, Caches.<VendorSpendSlot>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<VendorSpendSlot> findVendorSpendSlots(VendorSpendSlotStore store, VendorSpendSlotQuery query) {
        return query.apply(store.list());
    }
}
