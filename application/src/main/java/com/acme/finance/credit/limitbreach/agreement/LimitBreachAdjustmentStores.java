package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachAdjustmentStores {
    private LimitBreachAdjustmentStores() {}

    public static LimitBreachAdjustmentStore newMemoryLimitBreachAdjustmentStore() {
        return new MemoryLimitBreachAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachAdjustmentStore newCachedLimitBreachAdjustmentStore(LimitBreachAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachAdjustmentStore(
                inner,
                Caches.<LimitBreachAdjustment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LimitBreachAdjustment> findLimitBreachAdjustments(LimitBreachAdjustmentStore store, LimitBreachAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
