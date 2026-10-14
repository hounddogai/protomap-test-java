package com.acme.finance.credit.limitbreach.breachgroup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachOverrideStores {
    private LimitBreachOverrideStores() {}

    public static LimitBreachOverrideStore newMemoryLimitBreachOverrideStore() {
        return new MemoryLimitBreachOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachOverrideStore newCachedLimitBreachOverrideStore(LimitBreachOverrideStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachOverrideStore(
                inner,
                Caches.<LimitBreachOverride>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LimitBreachOverride> findLimitBreachOverrides(LimitBreachOverrideStore store, LimitBreachOverrideQuery query) {
        return query.apply(store.list());
    }
}
