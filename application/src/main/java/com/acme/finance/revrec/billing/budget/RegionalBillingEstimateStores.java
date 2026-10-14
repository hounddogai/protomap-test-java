package com.acme.finance.revrec.billing.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalBillingEstimateStores {
    private RegionalBillingEstimateStores() {}

    public static RegionalBillingEstimateStore newMemoryRegionalBillingEstimateStore() {
        return new MemoryRegionalBillingEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalBillingEstimateStore newCachedRegionalBillingEstimateStore(RegionalBillingEstimateStore inner, int ttl, Clock clock) {
        return new CachedRegionalBillingEstimateStore(
                inner,
                Caches.<RegionalBillingEstimate>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RegionalBillingEstimate> findRegionalBillingEstimates(RegionalBillingEstimateStore store, RegionalBillingEstimateQuery query) {
        return query.apply(store.list());
    }
}
