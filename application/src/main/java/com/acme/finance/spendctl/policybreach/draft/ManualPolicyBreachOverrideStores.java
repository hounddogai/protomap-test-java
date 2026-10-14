package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualPolicyBreachOverrideStores {
    private ManualPolicyBreachOverrideStores() {}

    public static ManualPolicyBreachOverrideStore newMemoryManualPolicyBreachOverrideStore() {
        return new MemoryManualPolicyBreachOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualPolicyBreachOverrideStore newCachedManualPolicyBreachOverrideStore(ManualPolicyBreachOverrideStore inner, int ttl, Clock clock) {
        return new CachedManualPolicyBreachOverrideStore(
                inner,
                Caches.<ManualPolicyBreachOverride>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ManualPolicyBreachOverride> findManualPolicyBreachOverrides(ManualPolicyBreachOverrideStore store, ManualPolicyBreachOverrideQuery query) {
        return query.apply(store.list());
    }
}
