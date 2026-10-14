package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryPolicyBreachOverrideStores {
    private PrimaryPolicyBreachOverrideStores() {}

    public static PrimaryPolicyBreachOverrideStore newMemoryPrimaryPolicyBreachOverrideStore() {
        return new MemoryPrimaryPolicyBreachOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryPolicyBreachOverrideStore newCachedPrimaryPolicyBreachOverrideStore(PrimaryPolicyBreachOverrideStore inner, int ttl, Clock clock) {
        return new CachedPrimaryPolicyBreachOverrideStore(
                inner,
                Caches.<PrimaryPolicyBreachOverride>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryPolicyBreachOverride> findPrimaryPolicyBreachOverrides(PrimaryPolicyBreachOverrideStore store, PrimaryPolicyBreachOverrideQuery query) {
        return query.apply(store.list());
    }
}
