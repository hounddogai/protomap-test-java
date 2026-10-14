package com.acme.finance.credit.limitbreach.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingLimitBreachOverrideStores {
    private RollingLimitBreachOverrideStores() {}

    public static RollingLimitBreachOverrideStore newMemoryRollingLimitBreachOverrideStore() {
        return new MemoryRollingLimitBreachOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingLimitBreachOverrideStore newCachedRollingLimitBreachOverrideStore(RollingLimitBreachOverrideStore inner, int ttl, Clock clock) {
        return new CachedRollingLimitBreachOverrideStore(
                inner,
                Caches.<RollingLimitBreachOverride>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RollingLimitBreachOverride> findRollingLimitBreachOverrides(RollingLimitBreachOverrideStore store, RollingLimitBreachOverrideQuery query) {
        return query.apply(store.list());
    }
}
