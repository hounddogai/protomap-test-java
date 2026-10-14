package com.acme.finance.spendctl.policybreach.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachWindowStores {
    private PolicyBreachWindowStores() {}

    public static PolicyBreachWindowStore newMemoryPolicyBreachWindowStore() {
        return new MemoryPolicyBreachWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachWindowStore newCachedPolicyBreachWindowStore(PolicyBreachWindowStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachWindowStore(inner, Caches.<PolicyBreachWindow>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<PolicyBreachWindow> findPolicyBreachWindows(PolicyBreachWindowStore store, PolicyBreachWindowQuery query) {
        return query.apply(store.list());
    }
}
