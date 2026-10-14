package com.acme.finance.spendctl.vendorspend.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientVendorSpendMilestoneStores {
    private LenientVendorSpendMilestoneStores() {}

    public static LenientVendorSpendMilestoneStore newMemoryLenientVendorSpendMilestoneStore() {
        return new MemoryLenientVendorSpendMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientVendorSpendMilestoneStore newCachedLenientVendorSpendMilestoneStore(LenientVendorSpendMilestoneStore inner, int ttl, Clock clock) {
        return new CachedLenientVendorSpendMilestoneStore(
                inner,
                Caches.<LenientVendorSpendMilestone>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LenientVendorSpendMilestone> findLenientVendorSpendMilestones(LenientVendorSpendMilestoneStore store, LenientVendorSpendMilestoneQuery query) {
        return query.apply(store.list());
    }
}
