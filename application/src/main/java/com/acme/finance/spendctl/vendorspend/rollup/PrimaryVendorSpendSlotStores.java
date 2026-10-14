package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryVendorSpendSlotStores {
    private PrimaryVendorSpendSlotStores() {}

    public static PrimaryVendorSpendSlotStore newMemoryPrimaryVendorSpendSlotStore() {
        return new MemoryPrimaryVendorSpendSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryVendorSpendSlotStore newCachedPrimaryVendorSpendSlotStore(PrimaryVendorSpendSlotStore inner, int ttl, Clock clock) {
        return new CachedPrimaryVendorSpendSlotStore(
                inner,
                Caches.<PrimaryVendorSpendSlot>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryVendorSpendSlot> findPrimaryVendorSpendSlots(PrimaryVendorSpendSlotStore store, PrimaryVendorSpendSlotQuery query) {
        return query.apply(store.list());
    }
}
