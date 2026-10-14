package com.acme.finance.spendctl.policybreach.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultPolicyBreachGroupStores {
    private DefaultPolicyBreachGroupStores() {}

    public static DefaultPolicyBreachGroupStore newMemoryDefaultPolicyBreachGroupStore() {
        return new MemoryDefaultPolicyBreachGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultPolicyBreachGroupStore newCachedDefaultPolicyBreachGroupStore(DefaultPolicyBreachGroupStore inner, int ttl, Clock clock) {
        return new CachedDefaultPolicyBreachGroupStore(
                inner,
                Caches.<DefaultPolicyBreachGroup>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<DefaultPolicyBreachGroup> findDefaultPolicyBreachGroups(DefaultPolicyBreachGroupStore store, DefaultPolicyBreachGroupQuery query) {
        return query.apply(store.list());
    }
}
