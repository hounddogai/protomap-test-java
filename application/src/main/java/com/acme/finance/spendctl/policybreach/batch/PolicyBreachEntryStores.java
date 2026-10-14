package com.acme.finance.spendctl.policybreach.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachEntryStores {
    private PolicyBreachEntryStores() {}

    public static PolicyBreachEntryStore newMemoryPolicyBreachEntryStore() {
        return new MemoryPolicyBreachEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachEntryStore newCachedPolicyBreachEntryStore(PolicyBreachEntryStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachEntryStore(inner, Caches.<PolicyBreachEntry>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PolicyBreachEntry> findPolicyBreachEntries(PolicyBreachEntryStore store, PolicyBreachEntryQuery query) {
        return query.apply(store.list());
    }
}
