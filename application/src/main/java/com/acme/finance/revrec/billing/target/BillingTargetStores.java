package com.acme.finance.revrec.billing.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingTargetStores {
    private BillingTargetStores() {}

    public static BillingTargetStore newMemoryBillingTargetStore() {
        return new MemoryBillingTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingTargetStore newCachedBillingTargetStore(BillingTargetStore inner, int ttl, Clock clock) {
        return new CachedBillingTargetStore(inner, Caches.<BillingTarget>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<BillingTarget> findBillingTargets(BillingTargetStore store, BillingTargetQuery query) {
        return query.apply(store.list());
    }
}
