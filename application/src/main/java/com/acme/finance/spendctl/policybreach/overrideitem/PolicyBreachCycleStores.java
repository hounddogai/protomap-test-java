package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachCycleStores {
    private PolicyBreachCycleStores() {}

    public static PolicyBreachCycleStore newMemoryPolicyBreachCycleStore() {
        return new MemoryPolicyBreachCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachCycleStore newCachedPolicyBreachCycleStore(PolicyBreachCycleStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachCycleStore(inner, Caches.<PolicyBreachCycle>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<PolicyBreachCycle> findPolicyBreachCycles(PolicyBreachCycleStore store, PolicyBreachCycleQuery query) {
        return query.apply(store.list());
    }
}
