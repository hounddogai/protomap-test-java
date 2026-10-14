package com.acme.finance.revrec.billing.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledBillingThresholdStores {
    private ScheduledBillingThresholdStores() {}

    public static ScheduledBillingThresholdStore newMemoryScheduledBillingThresholdStore() {
        return new MemoryScheduledBillingThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledBillingThresholdStore newCachedScheduledBillingThresholdStore(ScheduledBillingThresholdStore inner, int ttl, Clock clock) {
        return new CachedScheduledBillingThresholdStore(
                inner,
                Caches.<ScheduledBillingThreshold>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledBillingThreshold> findScheduledBillingThresholds(ScheduledBillingThresholdStore store, ScheduledBillingThresholdQuery query) {
        return query.apply(store.list());
    }
}
