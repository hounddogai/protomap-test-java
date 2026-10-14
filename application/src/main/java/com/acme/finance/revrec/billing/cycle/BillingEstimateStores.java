package com.acme.finance.revrec.billing.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingEstimateStores {
    private BillingEstimateStores() {}

    public static BillingEstimateStore newMemoryBillingEstimateStore() {
        return new MemoryBillingEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingEstimateStore newCachedBillingEstimateStore(BillingEstimateStore inner, int ttl, Clock clock) {
        return new CachedBillingEstimateStore(inner, Caches.<BillingEstimate>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<BillingEstimate> findBillingEstimates(BillingEstimateStore store, BillingEstimateQuery query) {
        return query.apply(store.list());
    }
}
