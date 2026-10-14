package com.acme.finance.spendctl.vendorspend.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendAllocationStores {
    private VendorSpendAllocationStores() {}

    public static VendorSpendAllocationStore newMemoryVendorSpendAllocationStore() {
        return new MemoryVendorSpendAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendAllocationStore newCachedVendorSpendAllocationStore(VendorSpendAllocationStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendAllocationStore(
                inner,
                Caches.<VendorSpendAllocation>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<VendorSpendAllocation> findVendorSpendAllocations(VendorSpendAllocationStore store, VendorSpendAllocationQuery query) {
        return query.apply(store.list());
    }
}
