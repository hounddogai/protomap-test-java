package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendMilestoneStores {
    private VendorSpendMilestoneStores() {}

    public static VendorSpendMilestoneStore newMemoryVendorSpendMilestoneStore() {
        return new MemoryVendorSpendMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendMilestoneStore newCachedVendorSpendMilestoneStore(VendorSpendMilestoneStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendMilestoneStore(
                inner,
                Caches.<VendorSpendMilestone>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<VendorSpendMilestone> findVendorSpendMilestones(VendorSpendMilestoneStore store, VendorSpendMilestoneQuery query) {
        return query.apply(store.list());
    }
}
