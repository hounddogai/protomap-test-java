package com.acme.finance.revrec.billing.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingGroupStores {
    private BillingGroupStores() {}

    public static BillingGroupStore newMemoryBillingGroupStore() {
        return new MemoryBillingGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingGroupStore newCachedBillingGroupStore(BillingGroupStore inner, int ttl, Clock clock) {
        return new CachedBillingGroupStore(inner, Caches.<BillingGroup>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<BillingGroup> findBillingGroups(BillingGroupStore store, BillingGroupQuery query) {
        return query.apply(store.list());
    }
}
