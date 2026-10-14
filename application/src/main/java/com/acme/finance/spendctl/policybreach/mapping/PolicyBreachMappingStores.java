package com.acme.finance.spendctl.policybreach.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachMappingStores {
    private PolicyBreachMappingStores() {}

    public static PolicyBreachMappingStore newMemoryPolicyBreachMappingStore() {
        return new MemoryPolicyBreachMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachMappingStore newCachedPolicyBreachMappingStore(PolicyBreachMappingStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachMappingStore(
                inner,
                Caches.<PolicyBreachMapping>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PolicyBreachMapping> findPolicyBreachMappings(PolicyBreachMappingStore store, PolicyBreachMappingQuery query) {
        return query.apply(store.list());
    }
}
