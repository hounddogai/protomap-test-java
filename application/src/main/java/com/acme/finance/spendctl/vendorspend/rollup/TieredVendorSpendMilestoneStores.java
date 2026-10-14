package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredVendorSpendMilestoneStores {
    private TieredVendorSpendMilestoneStores() {}

    public static TieredVendorSpendMilestoneStore newMemoryTieredVendorSpendMilestoneStore() {
        return new MemoryTieredVendorSpendMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredVendorSpendMilestoneStore newCachedTieredVendorSpendMilestoneStore(TieredVendorSpendMilestoneStore inner, int ttl, Clock clock) {
        return new CachedTieredVendorSpendMilestoneStore(
                inner,
                Caches.<TieredVendorSpendMilestone>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<TieredVendorSpendMilestone> findTieredVendorSpendMilestones(TieredVendorSpendMilestoneStore store, TieredVendorSpendMilestoneQuery query) {
        return query.apply(store.list());
    }
}
