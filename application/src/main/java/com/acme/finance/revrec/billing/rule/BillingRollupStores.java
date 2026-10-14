package com.acme.finance.revrec.billing.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingRollupStores {
    private BillingRollupStores() {}

    public static BillingRollupStore newMemoryBillingRollupStore() {
        return new MemoryBillingRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingRollupStore newCachedBillingRollupStore(BillingRollupStore inner, int ttl, Clock clock) {
        return new CachedBillingRollupStore(inner, Caches.<BillingRollup>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<BillingRollup> findBillingRollups(BillingRollupStore store, BillingRollupQuery query) {
        return query.apply(store.list());
    }
}
