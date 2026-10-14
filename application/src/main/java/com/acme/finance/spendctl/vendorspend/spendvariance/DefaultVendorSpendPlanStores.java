package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultVendorSpendPlanStores {
    private DefaultVendorSpendPlanStores() {}

    public static DefaultVendorSpendPlanStore newMemoryDefaultVendorSpendPlanStore() {
        return new MemoryDefaultVendorSpendPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultVendorSpendPlanStore newCachedDefaultVendorSpendPlanStore(DefaultVendorSpendPlanStore inner, int ttl, Clock clock) {
        return new CachedDefaultVendorSpendPlanStore(
                inner,
                Caches.<DefaultVendorSpendPlan>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<DefaultVendorSpendPlan> findDefaultVendorSpendPlans(DefaultVendorSpendPlanStore store, DefaultVendorSpendPlanQuery query) {
        return query.apply(store.list());
    }
}
