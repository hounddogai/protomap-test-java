package com.acme.finance.spendctl.policybreach.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachItemStores {
    private PolicyBreachItemStores() {}

    public static PolicyBreachItemStore newMemoryPolicyBreachItemStore() {
        return new MemoryPolicyBreachItemStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachItemStore newCachedPolicyBreachItemStore(PolicyBreachItemStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachItemStore(inner, Caches.<PolicyBreachItem>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PolicyBreachItem> findPolicyBreachItems(PolicyBreachItemStore store, PolicyBreachItemQuery query) {
        return query.apply(store.list());
    }
}
