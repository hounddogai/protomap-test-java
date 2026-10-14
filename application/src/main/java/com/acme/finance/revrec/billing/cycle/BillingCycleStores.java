package com.acme.finance.revrec.billing.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingCycleStores {
    private BillingCycleStores() {}

    public static BillingCycleStore newMemoryBillingCycleStore() {
        return new MemoryBillingCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingCycleStore newCachedBillingCycleStore(BillingCycleStore inner, int ttl, Clock clock) {
        return new CachedBillingCycleStore(inner, Caches.<BillingCycle>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<BillingCycle> findBillingCycles(BillingCycleStore store, BillingCycleQuery query) {
        return query.apply(store.list());
    }
}
