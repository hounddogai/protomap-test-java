package com.acme.finance.revrec.billing.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingThresholdStores {
    private BillingThresholdStores() {}

    public static BillingThresholdStore newMemoryBillingThresholdStore() {
        return new MemoryBillingThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingThresholdStore newCachedBillingThresholdStore(BillingThresholdStore inner, int ttl, Clock clock) {
        return new CachedBillingThresholdStore(inner, Caches.<BillingThreshold>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<BillingThreshold> findBillingThresholds(BillingThresholdStore store, BillingThresholdQuery query) {
        return query.apply(store.list());
    }
}
