package com.acme.finance.credit.limitbreach.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachBaselineStores {
    private LimitBreachBaselineStores() {}

    public static LimitBreachBaselineStore newMemoryLimitBreachBaselineStore() {
        return new MemoryLimitBreachBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachBaselineStore newCachedLimitBreachBaselineStore(LimitBreachBaselineStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachBaselineStore(
                inner,
                Caches.<LimitBreachBaseline>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LimitBreachBaseline> findLimitBreachBaselines(LimitBreachBaselineStore store, LimitBreachBaselineQuery query) {
        return query.apply(store.list());
    }
}
