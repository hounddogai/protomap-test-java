package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryVendorSpendMilestoneStores {
    private PrimaryVendorSpendMilestoneStores() {}

    public static PrimaryVendorSpendMilestoneStore newMemoryPrimaryVendorSpendMilestoneStore() {
        return new MemoryPrimaryVendorSpendMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryVendorSpendMilestoneStore newCachedPrimaryVendorSpendMilestoneStore(PrimaryVendorSpendMilestoneStore inner, int ttl, Clock clock) {
        return new CachedPrimaryVendorSpendMilestoneStore(
                inner,
                Caches.<PrimaryVendorSpendMilestone>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryVendorSpendMilestone> findPrimaryVendorSpendMilestones(PrimaryVendorSpendMilestoneStore store, PrimaryVendorSpendMilestoneQuery query) {
        return query.apply(store.list());
    }
}
